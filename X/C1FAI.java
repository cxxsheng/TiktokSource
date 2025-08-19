package X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.gaiax.data.assets.GXBinParser;
import com.alibaba.gaiax.template.GXTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.live.dsl.GXTemplateInfoSourceDelegate;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.dsl.TemplateLoader;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.1FAI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FAI {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_life_shelf_item", "live_life_expound_card"});
    public static final List<C1FAF> LIZIZ = new ArrayList();

    public static String LIZJ() {
        String strValueOf = String.valueOf(((InterfaceC1533830puM) LiveLifeSaaSUtil.LJIIIZ.getValue()).LIZLLL(LiveLifeSaaSUtil.LIZIZ(), "live_local_life_shelf_components"));
        if (strValueOf == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return strValueOf;
    }

    public static String LIZ(String oriTemplateId) {
        Intrinsics.checkNotNullParameter(oriTemplateId, "oriTemplateId");
        C2340481Gcl.LIZ.getClass();
        Object objLJII = LiveLifeSaaSUtil.LJII(Object.class, null, oriTemplateId);
        if (objLJII instanceof String) {
            String str = (String) objLJII;
            String strLIZIZ = LIZIZ(str);
            if (strLIZIZ == null || !new File(strLIZIZ).exists()) {
                str = oriTemplateId;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ori_id ");
            sb.append(oriTemplateId);
            sb.append(", final_id ");
            sb.append((Object) str);
            interfaceC1912620zlJLJ.d("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb));
            return str;
        }
        return oriTemplateId;
    }

    public static String LIZIZ(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        String strLIZIZ = ((InterfaceC1533830puM) LiveLifeSaaSUtil.LJIIIZ.getValue()).LIZIZ(LiveLifeSaaSUtil.LIZIZ(), "live_local_life_shelf_components");
        if (TextUtils.isEmpty(strLIZIZ)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append("/gaiaX_resource/");
        sb.append(templateId);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FAH] */
    public static void LIZLLL(Context context) {
        MutableLiveData<List<C1FAF>> mutableLiveData;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> list = LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((String) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Iterator it3 = ((ArrayList) LIZIZ).iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((C1FAF) next).LIZ, next2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1FAF c1faf = (C1FAF) next;
            if (c1faf == null || !c1faf.LIZJ || !Intrinsics.areEqual(c1faf.LIZIZ, LIZJ())) {
                arrayList2.add(next2);
            }
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id list ");
        sb.append(arrayList2);
        interfaceC1912620zlJLJ.i("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb));
        boolean z = TemplateLoader.LIZ;
        if (TemplateLoader.LIZ || arrayList2.isEmpty()) {
            mutableLiveData = TemplateLoader.LIZIZ;
        } else {
            C1FAH c1fah = TemplateLoader.LIZJ;
            if (c1fah != null) {
                QmiHandler.removeCallbacks2((Handler) TemplateLoader.LIZLLL.getValue(), c1fah);
            }
            TemplateLoader.LIZIZ = new MutableLiveData<>();
            TemplateLoader.LIZJ = new Runnable() { // from class: X.1FAH
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2 = TemplateLoader.LIZ;
                    TemplateLoader.LIZ = true;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it4 = arrayList2.iterator();
                    while (true) {
                        boolean z3 = false;
                        if (!it4.hasNext()) {
                            break;
                        }
                        final String str = (String) it4.next();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = GeckoXAdapter.INVALID_BUCKET_ID;
                        try {
                            String strLIZIZ = C1FAI.LIZIZ(str);
                            if (strLIZIZ != null) {
                                objectRef.element = C1FAI.LIZJ();
                                final JSONObject rVar = GXBinParser.INSTANCE.parser(new File(strLIZIZ));
                                C952350amU.LIZLLL(new Runnable() { // from class: X.1Fm6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
                                        GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
                                        String templateId = str;
                                        String version = objectRef.element;
                                        JSONObject data = rVar;
                                        geckoBinarySourceLIZ.getClass();
                                        Intrinsics.checkNotNullParameter(templateId, "templateId");
                                        Intrinsics.checkNotNullParameter(version, "version");
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        String layer = data.optString("layer");
                                        String css = data.optString("css");
                                        String dataBind = data.optString("databinding");
                                        String js = data.optString("js");
                                        ConcurrentHashMap<String, GXTemplate> concurrentHashMap = geckoBinarySourceLIZ.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(templateId);
                                        sb2.append(version);
                                        String strRelease = StringBuilderCache.release(sb2);
                                        Intrinsics.checkNotNullExpressionValue(layer, "layer");
                                        Intrinsics.checkNotNullExpressionValue(css, "css");
                                        Intrinsics.checkNotNullExpressionValue(dataBind, "dataBind");
                                        Intrinsics.checkNotNullExpressionValue(js, "js");
                                        concurrentHashMap.put(strRelease, new GXTemplate(templateId, "live_life_templates", version, layer, css, dataBind, js));
                                        GXTemplateInfoSourceDelegate gXTemplateInfoSourceDelegate = (GXTemplateInfoSourceDelegate) geckoBinarySourceLIZ.LIZJ.getValue();
                                        gXTemplateInfoSourceDelegate.getClass();
                                        InterfaceC2320871FmE interfaceC2320871FmE = gXTemplateInfoSourceDelegate.LIZ;
                                        if (interfaceC2320871FmE != null) {
                                            interfaceC2320871FmE.LIZ(templateId);
                                        }
                                        ConcurrentHashMap<String, GXTemplate> concurrentHashMap2 = geckoBinarySourceLIZ.LIZ;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(templateId);
                                        sb3.append(version);
                                        if (concurrentHashMap2.get(StringBuilderCache.release(sb3)) == null) {
                                            Iterator it5 = ((ArrayList) geckoBinarySourceLIZ.LIZIZ).iterator();
                                            while (it5.hasNext()) {
                                                ((InterfaceC2320841FmB) it5.next()).LIZ(templateId, version, data);
                                            }
                                        } else {
                                            Iterator it6 = ((ArrayList) geckoBinarySourceLIZ.LIZIZ).iterator();
                                            while (it6.hasNext()) {
                                                ((InterfaceC2320841FmB) it6.next()).LIZIZ(templateId, version, data);
                                            }
                                        }
                                    }
                                });
                                InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("加载 ");
                                sb2.append(str);
                                sb2.append(" 完成 version:");
                                sb2.append((String) objectRef.element);
                                interfaceC1912620zlJLJ2.i("TemplateLoader", StringBuilderCache.release(sb2));
                                z3 = true;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.l.dsl.TemplateLoader$startLoad$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            InterfaceC1912620zlJ interfaceC1912620zlJLJ3 = LiveLifeSaaSUtil.LJ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("模板文件加载异常 ");
                            sb3.append(str);
                            sb3.append(" version:");
                            sb3.append((String) objectRef.element);
                            interfaceC1912620zlJLJ3.e("TemplateLoader", StringBuilderCache.release(sb3), e);
                            C2340411Gce.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-87"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                        }
                        arrayList3.add(new C1FAF(str, (String) objectRef.element, z3));
                    }
                    boolean z4 = TemplateLoader.LIZ;
                    TemplateLoader.LIZ = false;
                    MutableLiveData<List<C1FAF>> mutableLiveData2 = TemplateLoader.LIZIZ;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(arrayList3);
                    }
                    TemplateLoader.LIZIZ = null;
                }
            };
            Handler handler = (Handler) TemplateLoader.LIZLLL.getValue();
            C1FAH c1fah2 = TemplateLoader.LIZJ;
            Intrinsics.checkNotNull(c1fah2);
            handler.post(c1fah2);
            mutableLiveData = TemplateLoader.LIZIZ;
        }
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(new Observer() { // from class: X.1FAG
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    List<C1FAF> resList = (List) obj;
                    Intrinsics.checkNotNullExpressionValue(resList, "resList");
                    for (C1FAF c1faf2 : resList) {
                        Iterator it4 = ((ArrayList) C1FAI.LIZIZ).iterator();
                        int i = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(((C1FAF) it4.next()).LIZ, c1faf2.LIZ)) {
                                if (i >= 0) {
                                    ((ArrayList) C1FAI.LIZIZ).set(i, c1faf2);
                                }
                            } else {
                                i++;
                            }
                        }
                        ((ArrayList) C1FAI.LIZIZ).add(c1faf2);
                        InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("templateLoadState id:");
                        sb2.append(c1faf2.LIZ);
                        sb2.append(" result:");
                        sb2.append(c1faf2.LIZJ);
                        sb2.append(" version:");
                        sb2.append(c1faf2.LIZIZ);
                        interfaceC1912620zlJLJ2.i("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
    }
}
