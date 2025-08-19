package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902960ZNr implements Observer<C902970ZNs> {
    public boolean a;
    public boolean b;
    public boolean c;
    public final HashMap<String, String> d = new HashMap<>();
    public long e = -1;
    public long f = -1;
    public long g = -1;
    public boolean h;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws NumberFormatException {
        boolean z;
        long j;
        long j2;
        String str;
        String str2;
        long j3;
        String str3;
        String strValueOf;
        C902970ZNs c902970ZNs = (C902970ZNs) obj;
        if (c902970ZNs != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("New VrBgLogData received: ");
            sb.append(c902970ZNs);
            sb.append('.');
            ALogger.d("VrBgImageEventController", StringBuilderCache.release(sb));
            boolean z2 = c902970ZNs.LIZ;
            if (z2) {
                this.a = z2;
                ALogger.d("VrBgImageEventController", "Room entered.");
            }
            boolean z3 = c902970ZNs.LIZIZ;
            if (z3) {
                this.b = z3;
                ALogger.d("VrBgImageEventController", "First frame rendered.");
            }
            boolean z4 = c902970ZNs.LIZJ;
            if (z4) {
                this.c = z4;
                ALogger.d("VrBgImageEventController", "Background image rendered.");
            }
            HashMap<String, String> map = c902970ZNs.LIZLLL;
            boolean z5 = c902970ZNs.LIZJ;
            if (!c902970ZNs.LIZIZ && !c902970ZNs.LIZ) {
                z = false;
            } else {
                z = true;
            }
            String str4 = "";
            if (z5) {
                try {
                    str2 = map.get("bg_render_end_time");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.vr.vrb", "paex", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                } else {
                    j = -1;
                }
                this.f = j;
                try {
                    str = map.get("1k_bg_render_end_time");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.vr.vrb", "paex", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str != null) {
                    j2 = Long.parseLong(str);
                } else {
                    j2 = -1;
                }
                this.g = j2;
                HashMap<String, String> map2 = this.d;
                String str5 = map.get("vr_view");
                if (str5 == null) {
                    str5 = "";
                }
                map2.put("vr_view", str5);
            }
            if (z) {
                try {
                    str3 = map.get("preview_render_start_time");
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.pl.vr.vrb", "paex", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str3 != null) {
                    j3 = Long.parseLong(str3);
                } else {
                    j3 = -1;
                }
                this.e = j3;
                this.h = Intrinsics.areEqual("true", map.get("enter_from_preview"));
                HashMap<String, String> map3 = this.d;
                String str6 = map.get("anchor_id");
                if (str6 == null) {
                    str6 = "";
                }
                map3.put("anchor_id", str6);
                HashMap<String, String> map4 = this.d;
                String str7 = map.get("room_id");
                if (str7 == null) {
                    str7 = "";
                }
                map4.put("room_id", str7);
                HashMap<String, String> map5 = this.d;
                String str8 = map.get("enter_method");
                if (str8 == null) {
                    str8 = "";
                }
                map5.put("enter_method", str8);
                HashMap<String, String> map6 = this.d;
                String str9 = map.get("enter_from_merge");
                if (str9 == null) {
                    str9 = "";
                }
                map6.put("enter_from_merge", str9);
                HashMap<String, String> map7 = this.d;
                String str10 = map.get("vr_type");
                if (str10 == null) {
                    str10 = "";
                }
                map7.put("vr_type", str10);
                HashMap<String, String> map8 = this.d;
                String str11 = map.get("vr_sub_type");
                if (str11 == null) {
                    str11 = "";
                }
                map8.put("vr_sub_type", str11);
                HashMap<String, String> map9 = this.d;
                String str12 = map.get("image_type");
                if (str12 == null) {
                    str12 = "";
                }
                map9.put("image_type", str12);
                HashMap<String, String> map10 = this.d;
                String str13 = map.get("is_preview");
                if (str13 == null) {
                    str13 = "";
                }
                map10.put("is_preview", str13);
                HashMap<String, String> map11 = this.d;
                String str14 = map.get("enter_duration");
                if (str14 == null) {
                    str14 = "";
                }
                map11.put("enter_duration", str14);
                HashMap<String, String> map12 = this.d;
                String str15 = map.get("is_preview");
                if (str15 != null) {
                    str4 = str15;
                }
                map12.put("is_preview", str4);
            }
            if ((this.a || this.b) && this.c) {
                if (this.h) {
                    ALogger.d("VrBgImageEventController", "Skip upload background duration because entered from preview.");
                } else {
                    HashMap<String, String> map13 = this.d;
                    long j4 = this.f;
                    long j5 = this.e;
                    String strValueOf2 = "0";
                    if (j4 <= j5) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(j4 - j5);
                    }
                    map13.put("duration", strValueOf);
                    HashMap<String, String> map14 = this.d;
                    long j6 = this.g;
                    long j7 = this.e;
                    if (j6 > j7) {
                        strValueOf2 = String.valueOf(j6 - j7);
                    }
                    map14.put("duration_1k", strValueOf2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Ready to upload background image event with content: ");
                sb2.append(this.d);
                sb2.append('.');
                ALogger.d("VrBgImageEventController", StringBuilderCache.release(sb2));
                MiddlewareLiveLogger.inst().sendLog("livesdk_virtual_live_background_duration", this.d, new Object[0]);
                ALogger.d("VrBgImageEventController", "Background image event has been uploaded, ready to reset data.");
                this.a = false;
                this.b = false;
                this.c = false;
                this.e = -1L;
                this.f = -1L;
                this.g = -1L;
                this.h = false;
                this.d.clear();
            }
        }
    }
}
