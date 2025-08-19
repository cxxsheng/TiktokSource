package com.alibaba.gaiax.data.assets;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes46.dex */
public class GXAssetsTemplate implements GXRegisterCenterApi.GXIExtensionTemplateSource {
    public final Context context;
    public final Map<String, List<GXTemplate>> templateCache;

    public Context getContext() {
        return this.context;
    }

    public GXAssetsTemplate(Context context) {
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

    private final String readFileFromAssets(String str) {
        BufferedReader bufferedReader;
        String text;
        AssetManager assets;
        InputStream inputStreamOpen;
        try {
            Resources resources = getContext().getResources();
            if (resources != null && (assets = resources.getAssets()) != null && (inputStreamOpen = assets.open(str)) != null) {
                Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
            } else {
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                try {
                    text = TextStreamsKt.readText(bufferedReader);
                } finally {
                }
            } else {
                text = null;
            }
            CloseableKt.closeFinally(bufferedReader, null);
            return text;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
    public GXTemplate getTemplate(GXTemplateItem gxTemplateItem) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        GXTemplate fromCache = getFromCache(gxTemplateItem.getBizId(), gxTemplateItem.getTemplateId());
        if (fromCache != null) {
            return fromCache;
        }
        String bundle = gxTemplateItem.getBundle();
        if (bundle.length() == 0) {
            bundle = gxTemplateItem.getBizId();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bundle);
        sb.append('/');
        sb.append(gxTemplateItem.getTemplateId());
        sb.append("/index.json");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bundle);
        sb2.append('/');
        sb2.append(gxTemplateItem.getTemplateId());
        sb2.append("/index.css");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(bundle);
        sb3.append('/');
        sb3.append(gxTemplateItem.getTemplateId());
        sb3.append("/index.databinding");
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(bundle);
        sb4.append('/');
        sb4.append(gxTemplateItem.getTemplateId());
        sb4.append("/index.js");
        String strRelease4 = StringBuilderCache.release(sb4);
        String fileFromAssets = readFileFromAssets(strRelease);
        String fileFromAssets2 = readFileFromAssets(strRelease2);
        String fileFromAssets3 = readFileFromAssets(strRelease3);
        String fileFromAssets4 = readFileFromAssets(strRelease4);
        if (fileFromAssets != null) {
            String templateId = gxTemplateItem.getTemplateId();
            String bizId = gxTemplateItem.getBizId();
            if (fileFromAssets2 == null) {
                fileFromAssets2 = "";
            }
            if (fileFromAssets3 == null) {
                fileFromAssets3 = "";
            }
            if (fileFromAssets4 == null) {
                fileFromAssets4 = "";
            }
            GXTemplate gXTemplate = new GXTemplate(templateId, bizId, GeckoXAdapter.INVALID_BUCKET_ID, fileFromAssets, fileFromAssets2, fileFromAssets3, fileFromAssets4);
            gXTemplate.setType("assets");
            addToCache(gXTemplate);
            return gXTemplate;
        }
        return null;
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
}
