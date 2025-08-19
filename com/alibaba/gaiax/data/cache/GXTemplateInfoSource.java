package com.alibaba.gaiax.data.cache;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplateInfoSource implements GXRegisterCenter.GXIExtensionTemplateInfoSource {
    public static final Companion Companion = new Companion();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(3));
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, GXTemplateInfo>> dataCache = new ConcurrentHashMap<>();

    public static final class Companion {
        public final GXTemplateInfoSource getInstance() {
            return (GXTemplateInfoSource) GXTemplateInfoSource.instance$delegate.getValue();
        }
    }

    public final void clean() {
        this.dataCache.clear();
    }

    @Override // com.alibaba.gaiax.GXRegisterCenter.GXIExtensionTemplateInfoSource
    public GXTemplateInfo getTemplateInfo(GXTemplateItem gxTemplateItem) {
        GXTemplateInfo gXTemplateInfo;
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        if (exist(gxTemplateItem.getBizId(), gxTemplateItem.getTemplateId())) {
            ConcurrentHashMap<String, GXTemplateInfo> concurrentHashMap = this.dataCache.get(gxTemplateItem.getBizId());
            if (concurrentHashMap != null && (gXTemplateInfo = concurrentHashMap.get(gxTemplateItem.getTemplateId())) != null) {
                return gXTemplateInfo;
            }
            throw new IllegalArgumentException("Template exist but reference is null");
        }
        GXTemplateInfo gXTemplateInfoCreateTemplate = GXTemplateInfo.Companion.createTemplate(gxTemplateItem);
        ConcurrentHashMap<String, GXTemplateInfo> concurrentHashMap2 = this.dataCache.get(gxTemplateItem.getBizId());
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            this.dataCache.put(gxTemplateItem.getBizId(), concurrentHashMap2);
        }
        concurrentHashMap2.put(gxTemplateItem.getTemplateId(), gXTemplateInfoCreateTemplate);
        collectionNestTemplate(concurrentHashMap2, gXTemplateInfoCreateTemplate);
        return gXTemplateInfoCreateTemplate;
    }

    private final boolean exist(String str, String str2) {
        ConcurrentHashMap<String, GXTemplateInfo> concurrentHashMap = this.dataCache.get(str);
        if (concurrentHashMap != null && concurrentHashMap.get(str2) != null) {
            return true;
        }
        return false;
    }

    public final void clearByTemplateId(String templateBiz, String templateId) {
        Intrinsics.checkNotNullParameter(templateBiz, "templateBiz");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        ConcurrentHashMap<String, GXTemplateInfo> concurrentHashMap = this.dataCache.get(templateBiz);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(templateId);
        }
    }

    private final void collectionNestTemplate(ConcurrentHashMap<String, GXTemplateInfo> concurrentHashMap, GXTemplateInfo gXTemplateInfo) {
        List<GXTemplateInfo> children = gXTemplateInfo.getChildren();
        if (children != null) {
            for (GXTemplateInfo gXTemplateInfo2 : children) {
                concurrentHashMap.put(gXTemplateInfo2.getLayer().getId(), gXTemplateInfo2);
                if (gXTemplateInfo2.getChildren() != null && (!r0.isEmpty())) {
                    collectionNestTemplate(concurrentHashMap, gXTemplateInfo2);
                }
            }
        }
    }
}
