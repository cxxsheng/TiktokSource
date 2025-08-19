package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.133y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199919133y implements AnonymousClass1344 {
    public static final C199919133y LIZIZ = new C199919133y();
    public static final C199920133z LIZ = new C199920133z();

    @Override // X.AnonymousClass1344
    public final C136P LIZ(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (category.hashCode()) {
            case -2030680423:
                if (!category.equals("solaria")) {
                    return null;
                }
                return new C136P() { // from class: X.12wD
                    public final List<String> LIZLLL = new ArrayList();

                    @Override // X.C136P
                    public final String LIZIZ() {
                        return "solaria";
                    }

                    @Override // X.C136P
                    public final List<String> LIZJ() {
                        return CollectionsKt__CollectionsJVMKt.listOf("on_predict");
                    }

                    @Override // X.C136P
                    public final void LIZLLL(C501140JeH c501140JeH) {
                        Object objLIZ;
                        List listSplit$default;
                        Object obj = null;
                        if (c501140JeH != null) {
                            objLIZ = c501140JeH.LIZ("sub_type");
                        } else {
                            objLIZ = null;
                        }
                        if (objLIZ instanceof String) {
                            obj = objLIZ;
                        }
                        String str = (String) obj;
                        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'|'}, false, 0, 6, (Object) null)) != null) {
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                ((ArrayList) this.LIZLLL).add(it.next());
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SolariaCollector.onAttach: solariaKeys=");
                        sb.append(this.LIZLLL);
                        StringBuilderCache.release(sb);
                    }

                    @Override // X.C136P
                    public final void LJ(C19958512wG event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!((ArrayList) this.LIZLLL).isEmpty()) {
                            C594802Dn c594802DnLIZ = C595102Dq.LIZ();
                            Iterator it = ((ArrayList) this.LIZLLL).iterator();
                            while (it.hasNext()) {
                                String str = (String) it.next();
                                Object objLJFF = c594802DnLIZ.LJFF(str, null);
                                if (objLJFF != null) {
                                    if (objLJFF instanceof String) {
                                        try {
                                            LJFF(Double.valueOf(Double.parseDouble((String) objLJFF)), str);
                                        } catch (NumberFormatException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.pyt.col.SolariaCollector", "runCollection", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                            LJFF(objLJFF, str);
                                        }
                                    } else {
                                        LJFF(objLJFF, str);
                                    }
                                }
                            }
                            LIZ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("----[");
                        sb.append("solaria");
                        sb.append("][");
                        sb.append(event.LIZIZ);
                        sb.append("][");
                        sb.append(event.LIZ);
                        sb.append("]: ");
                        sb.append(this.LIZIZ);
                        StringBuilderCache.release(sb);
                    }
                };
            case -1077756671:
                if (!category.equals("memory")) {
                    return null;
                }
                return new C136P() { // from class: X.136M
                    public C199990136r LIZLLL;

                    @Override // X.C136P
                    public final String LIZIZ() {
                        return "memory";
                    }

                    @Override // X.C136P
                    public final List<String> LIZJ() {
                        return CollectionsKt__CollectionsJVMKt.listOf("on_predict");
                    }

                    @Override // X.C136P
                    public final void LIZLLL(C501140JeH c501140JeH) {
                        C199990136r c199990136r;
                        Context context = this.LIZ.getContext();
                        if (context == null) {
                            c199990136r = null;
                        } else {
                            c199990136r = new C199990136r(context);
                        }
                        Intrinsics.checkNotNullExpressionValue(c199990136r, "SamplerFactory.create(co…xt, MemoryConfig.DEFAULT)");
                        this.LIZLLL = c199990136r;
                    }

                    @Override // X.C136P
                    public final void LJ(C19958512wG event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        C199990136r c199990136r = this.LIZLLL;
                        if (c199990136r == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sampler");
                        }
                        C199989136q stat = (C199989136q) c199990136r.LIZIZ(event.LIZ);
                        Intrinsics.checkNotNullExpressionValue(stat, "stat");
                        LJFF(Double.valueOf(stat.LJFF), "java_used_ratio");
                        LJFF(Long.valueOf(stat.LJI), "block_gc_count");
                        LJFF(Long.valueOf(stat.LJII), "block_gc_time");
                        LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("----[");
                        sb.append("memory");
                        sb.append("][");
                        sb.append(event.LIZIZ);
                        sb.append("][");
                        sb.append(event.LIZ);
                        sb.append("]: ");
                        sb.append(stat);
                        StringBuilderCache.release(sb);
                    }
                };
            case 98728:
                if (!category.equals("cpu")) {
                    return null;
                }
                return LIZ.LIZJ;
            case 3029746:
                if (!category.equals("boot")) {
                    return null;
                }
                return new C136P() { // from class: X.12wE
                    public final List<String> LIZLLL = new ArrayList();

                    @Override // X.C136P
                    public final String LIZIZ() {
                        return "boot";
                    }

                    @Override // X.C136P
                    public final List<String> LIZJ() {
                        return CollectionsKt__CollectionsJVMKt.listOf("boot");
                    }

                    @Override // X.C136P
                    public final void LIZLLL(C501140JeH c501140JeH) {
                        Object objLIZ;
                        List listSplit$default;
                        Object obj = null;
                        if (c501140JeH != null) {
                            objLIZ = c501140JeH.LIZ("sub_type");
                        } else {
                            objLIZ = null;
                        }
                        if (objLIZ instanceof String) {
                            obj = objLIZ;
                        }
                        String str = (String) obj;
                        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'|'}, false, 0, 6, (Object) null)) != null) {
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                ((ArrayList) this.LIZLLL).add(it.next());
                            }
                        }
                    }

                    @Override // X.C136P
                    public final void LJ(C19958512wG event) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (((ArrayList) this.LIZLLL).isEmpty()) {
                            return;
                        }
                        Iterator it = ((ArrayList) this.LIZLLL).iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            Map<String, Object> map = event.LIZJ;
                            if (map != null && (obj = ((HashMap) map).get(str)) != null) {
                                LJFF(obj, str);
                            }
                        }
                        LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("----[");
                        sb.append("boot");
                        sb.append("][");
                        sb.append(event.LIZIZ);
                        sb.append("][");
                        sb.append(event.LIZ);
                        sb.append("]: ");
                        sb.append(this.LIZIZ);
                        StringBuilderCache.release(sb);
                    }
                };
            case 3443508:
                if (!category.equals("play")) {
                    return null;
                }
                return new C136P() { // from class: X.12wF
                    @Override // X.C136P
                    public final String LIZIZ() {
                        return "play";
                    }

                    @Override // X.C136P
                    public final List<String> LIZJ() {
                        return CollectionsKt__CollectionsJVMKt.listOf("video_play");
                    }

                    @Override // X.C136P
                    public final void LJ(C19958512wG event) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Map<String, Object> map = event.LIZJ;
                        if (map != null && (obj = ((HashMap) map).get("video_play_quality")) != null) {
                            LJFF(obj, "first_frame_render_dur");
                        }
                        LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("----[");
                        sb.append("play");
                        sb.append("][");
                        sb.append(event.LIZIZ);
                        sb.append("][");
                        sb.append(event.LIZ);
                        sb.append("]: ");
                        sb.append(this.LIZIZ);
                        StringBuilderCache.release(sb);
                    }
                };
            case 106858757:
                if (!category.equals("power")) {
                    return null;
                }
                return LIZ.LIZLLL;
            default:
                return null;
        }
    }
}
