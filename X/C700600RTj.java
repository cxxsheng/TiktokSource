package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.common.exception.UnzipException;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700600RTj implements C0RTU {
    public static final C700600RTj LIZ = new C700600RTj();

    public static String LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("personalEffect");
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0RTU
    public final Map<String, List<String>> LIZIZ() {
        Map<String, ?> all = Keva.getRepo("personal_effect").getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            map.put(entry.getKey(), StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"#######"}, false, 0, 6, (Object) null));
        }
        return map;
    }

    @Override // X.C0RTU
    public final boolean LJII(C0RQZ resourceId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        return FileUtils.INSTANCE.checkFileExists(LJIIL(resourceId));
    }

    @Override // X.C0RTU
    public final boolean LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return !C410370FwG.LIZ((List) ((HashMap) LIZIZ()).get(id));
    }

    @Override // X.C0RTU
    public final String LJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIJJI());
        sb.append(File.separator);
        sb.append(id);
        return StringBuilderCache.release(sb);
    }

    public static List LJIIJ(List resourceList) {
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        ArrayList arrayList = new ArrayList();
        Iterator it = resourceList.iterator();
        while (it.hasNext()) {
            arrayList.add(LJIIL((C0RQZ) it.next()));
        }
        return arrayList;
    }

    public static String LJIIL(C0RQZ resourceBean) {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resourceBean.LIZLLL());
        sb.append(File.separator);
        sb.append(resourceBean.LIZ());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0RTU
    public final void LJ(C0RQZ resourceBean) throws Exception {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        String strLJFF = LJFF(resourceBean);
        try {
            C2315281FdD.LJIIJJI(strLJFF, LJIIL(resourceBean));
        } catch (UnzipException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.do.res30", "unzres2", "com/ss/android/ugc/effectmanager/common/exception/UnzipException", ProfileManager.VERSION);
            C2315281FdD.LJ(LJIIL(resourceBean));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2315281FdD.LJ(strLJFF);
    }

    @Override // X.C0RTU
    public final String LJFF(C0RQZ resourceBean) {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resourceBean.LIZLLL());
        sb.append(File.separator);
        sb.append(resourceBean.LIZ());
        sb.append(".zip");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIZ(Effect effect, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append(effect.getId());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0RTU
    public final Effect LIZJ(ResourceListModel model, List<C0RQZ> resourceList) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        UUID uuidRandomUUID = UUID.randomUUID();
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        effect.setEffectId(string);
        String string2 = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        effect.setId(string2);
        String param = model.getParam();
        if (param == null) {
            param = "";
        }
        effect.setExtra(param);
        UrlModel urlModel = new UrlModel(new ArrayList(), null, null, null);
        List<String> listLJFF = C0RQX.LJFF(model.getIconUri(), model.getUrlPrefix());
        Intrinsics.checkNotNullExpressionValue(listLJFF, "getUrl(...)");
        urlModel.setUrlList(listLJFF);
        effect.setIconUrl(urlModel);
        effect.setComposerPath(LJIIJ(resourceList));
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), model);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        effect.setResourceId(json);
        return effect;
    }

    @Override // X.C0RTU
    public final void LIZLLL(int i, StickerWrapper stickerWrapper, List<StickerWrapper> wrapperList, String dir) {
        Object[] array;
        List<String> composerPath;
        Intrinsics.checkNotNullParameter(wrapperList, "wrapperList");
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (stickerWrapper == null) {
            return;
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memoji: modify: ");
        List<String> composerPath2 = stickerWrapper.a.getComposerPath();
        if (composerPath2 != null) {
            array = composerPath2.toArray(new String[0]);
        } else {
            array = null;
        }
        sb.append(Arrays.toString(array));
        C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
        StickerWrapper stickerWrapper2 = wrapperList.set(i, stickerWrapper);
        if (stickerWrapper2 != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = wrapperList.iterator();
            while (it.hasNext()) {
                Effect effect = ((StickerWrapper) it.next()).a;
                if (effect != null && (composerPath = effect.getComposerPath()) != null) {
                    Iterator<T> it2 = composerPath.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(it2.next());
                    }
                }
            }
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = new StringBuilder("memoji: all path: ");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(wrapperList, 10));
            Iterator<T> it3 = wrapperList.iterator();
            while (it3.hasNext()) {
                arrayList.add(((StickerWrapper) it3.next()).a);
            }
            sb2.append(arrayList);
            C1G59.LIZJ(c418520GMl2, sb2.toString());
            Effect effect2 = stickerWrapper2.a;
            Intrinsics.checkNotNullExpressionValue(effect2, "getEffect(...)");
            C2315281FdD.LJ(LJIIIZ(effect2, dir));
            List<String> composerPath3 = stickerWrapper2.a.getComposerPath();
            if (composerPath3 != null) {
                for (String str : composerPath3) {
                    if (!hashSet.contains(str)) {
                        C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("memoji: delete path: ");
                        sb3.append(str);
                        C1G59.LIZJ(c418520GMl3, StringBuilderCache.release(sb3));
                        C2315281FdD.LJ(str);
                    }
                }
            }
        }
    }

    @Override // X.C0RTU
    public final void LJIIIIZZ(String id, String dir, List<StickerWrapper> wrapperList, StickerWrapper stickerWrapper) throws Throwable {
        String extra;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(wrapperList, "wrapperList");
        if (stickerWrapper == null) {
            return;
        }
        Effect effect = stickerWrapper.a;
        Intrinsics.checkNotNullExpressionValue(effect, "getEffect(...)");
        String strLJIIIZ = LJIIIZ(effect, dir);
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(strLJIIIZ)), Charsets.UTF_8);
        Throwable th = null;
        Object[] array = null;
        try {
            gson.toJson(stickerWrapper.a, outputStreamWriter);
            CloseableKt.closeFinally(outputStreamWriter, null);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = wrapperList.iterator();
            while (it.hasNext()) {
                Effect effect2 = ((StickerWrapper) it.next()).a;
                if (effect2 != null && (extra = effect2.getExtra()) != null) {
                    arrayList.add(LJIIIZ(effect2, dir));
                    arrayList2.add(extra);
                }
            }
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            List<String> composerPath = stickerWrapper.a.getComposerPath();
            if (composerPath != null) {
                array = composerPath.toArray(new String[0]);
            }
            C1G59.LIZJ(c418520GMl, O.C("memoji: save effect composer: ", Arrays.toString(array)));
            Keva.getRepo("personal_effect").storeString(id, CollectionsKt___CollectionsKt.joinToString$default(arrayList, "#######", null, null, 0, null, null, 62, null));
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.do.res30", "saper5ef", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(outputStreamWriter, th);
                throw th;
            }
        }
    }
}
