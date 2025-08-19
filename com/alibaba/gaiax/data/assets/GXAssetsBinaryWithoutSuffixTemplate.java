package com.alibaba.gaiax.data.assets;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXAssetsBinaryWithoutSuffixTemplate implements GXRegisterCenterApi.GXIExtensionTemplateSource {
    public final Context context;
    public final Map<String, List<GXTemplate>> templateCache;

    public final Context getContext() {
        return this.context;
    }

    public GXAssetsBinaryWithoutSuffixTemplate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.templateCache = new LinkedHashMap();
    }

    private final void addToCache(GXTemplate gXTemplate) {
        List<GXTemplate> arrayList = this.templateCache.get(gXTemplate.getBiz());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.templateCache.put(gXTemplate.getBiz(), arrayList);
        }
        arrayList.add(gXTemplate);
    }

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
    public GXTemplate getTemplate(GXTemplateItem gxTemplateItem) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        GXTemplate fromCache = getFromCache(gxTemplateItem.getBizId(), gxTemplateItem.getTemplateId());
        if (fromCache != null) {
            return fromCache;
        }
        byte[] templateContents = getTemplateContents(gxTemplateItem);
        if (templateContents != null) {
            GXTemplate gXTemplateCreateTemplate = createTemplate(templateContents, gxTemplateItem.getBizId(), gxTemplateItem.getTemplateId());
            gXTemplateCreateTemplate.setType("assets_binary");
            addToCache(gXTemplateCreateTemplate);
            return getFromCache(gxTemplateItem.getBizId(), gxTemplateItem.getTemplateId());
        }
        return null;
    }

    private final byte[] getTemplateContents(GXTemplateItem gXTemplateItem) throws IOException {
        boolean z;
        AssetManager assets;
        try {
            String bundle = gXTemplateItem.getBundle();
            if (bundle.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bundle = gXTemplateItem.getBizId();
            }
            Resources resources = this.context.getResources();
            if (resources != null && (assets = resources.getAssets()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(bundle);
                sb.append('/');
                sb.append(gXTemplateItem.getTemplateId());
                InputStream inputStreamOpen = assets.open(StringBuilderCache.release(sb));
                if (inputStreamOpen != null) {
                    try {
                        byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        return bytes;
                    } finally {
                    }
                }
            }
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    private final GXTemplate getFromCache(String str, String str2) {
        List<GXTemplate> list = this.templateCache.get(str);
        Object next = null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((GXTemplate) obj).getId(), str2)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String version = ((GXTemplate) next).getVersion();
                do {
                    Object next2 = it.next();
                    String version2 = ((GXTemplate) next2).getVersion();
                    if (version.compareTo(version2) < 0) {
                        next = next2;
                        version = version2;
                    }
                } while (it.hasNext());
            }
        }
        return (GXTemplate) next;
    }

    private final GXTemplate createTemplate(byte[] bArr, String str, String str2) throws JSONException {
        JSONObject rVar = GXBinParser.INSTANCE.parser(bArr);
        String strOptString = rVar.optString("layer", null);
        if (strOptString != null) {
            String css = rVar.optString("css", null);
            String dataBind = rVar.optString("databinding", null);
            String js = rVar.optString("js", null);
            Intrinsics.checkNotNullExpressionValue(css, "css");
            Intrinsics.checkNotNullExpressionValue(dataBind, "dataBind");
            Intrinsics.checkNotNullExpressionValue(js, "js");
            return new GXTemplate(str2, str, GeckoXAdapter.INVALID_BUCKET_ID, strOptString, css, dataBind, js);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Layer mustn't empty, templateBiz = ");
        sb.append(str);
        sb.append(", templateId = ");
        sb.append(str2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
