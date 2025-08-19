package X;

import android.net.Uri;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543100q9J {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(final C1543000q99 c1543000q99) {
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) c1543000q99.LJIILJJIL);
        if (str == null) {
            str = "init";
        }
        switch (str.hashCode()) {
            case -1867169789:
                if (str.equals("success")) {
                    new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9V
                        @Override // X.AbstractC1516870pT0
                        public final String LIZ() {
                            return "rifle_load_finish";
                        }

                        @Override // X.AbstractC1516870pT0
                        public final void LIZIZ() {
                            C1543000q99 c1543000q992 = this.LIZ;
                            if (c1543000q992.LJFF) {
                                return;
                            }
                            c1543000q992.LJFF = true;
                            super.LIZIZ();
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case -1281977283:
                if (str.equals("failed")) {
                    new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9V
                        @Override // X.AbstractC1516870pT0
                        public final String LIZ() {
                            return "rifle_load_finish";
                        }

                        @Override // X.AbstractC1516870pT0
                        public final void LIZIZ() {
                            C1543000q99 c1543000q992 = this.LIZ;
                            if (c1543000q992.LJFF) {
                                return;
                            }
                            c1543000q992.LJFF = true;
                            super.LIZIZ();
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case -884730095:
                if (str.equals("real_init") && !c1543000q99.LJJIII) {
                    new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9X
                        @Override // X.AbstractC1516870pT0
                        public final String LIZ() {
                            return "rifle_load_init";
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case 3237136:
                if (str.equals("init") && c1543000q99.LJJIII) {
                    new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9X
                        @Override // X.AbstractC1516870pT0
                        public final String LIZ() {
                            return "rifle_load_init";
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case 1090594823:
                if (str.equals(BuildConfig.BUILD_TYPE)) {
                    if (c1543000q99.LJJIII || ((ArrayList) c1543000q99.LJIILJJIL).contains("real_init")) {
                        new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9V
                            @Override // X.AbstractC1516870pT0
                            public final String LIZ() {
                                return "rifle_load_finish";
                            }

                            @Override // X.AbstractC1516870pT0
                            public final void LIZIZ() {
                                C1543000q99 c1543000q992 = this.LIZ;
                                if (c1543000q992.LJFF) {
                                    return;
                                }
                                c1543000q992.LJFF = true;
                                super.LIZIZ();
                            }
                        }.LIZIZ();
                        new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9N
                            @Override // X.AbstractC1516870pT0
                            public final String LIZ() {
                                return "rifle_load_duration";
                            }

                            {
                                String str2;
                                super(c1543000q99);
                                if (c1543000q99.LJJIII) {
                                    str2 = "init";
                                } else {
                                    str2 = "real_init";
                                }
                                long jLIZLLL = c1543000q99.LIZLLL("start", "resolved", false);
                                if (jLIZLLL > 0 && jLIZLLL <= 100000) {
                                    put("params_resolve_duration", jLIZLLL);
                                }
                                long jLIZLLL2 = c1543000q99.LIZLLL("start", "created", false);
                                if (jLIZLLL2 > 0 && jLIZLLL2 <= 100000) {
                                    put("instance_created_duration", jLIZLLL2);
                                }
                                long jLIZLLL3 = c1543000q99.LIZLLL(str2, "success", false);
                                if (jLIZLLL3 > 0 && jLIZLLL3 <= 100000) {
                                    put("load_success_duration", jLIZLLL3);
                                }
                                long jLIZLLL4 = c1543000q99.LIZLLL(str2, "failed", false);
                                if (jLIZLLL4 > 0 && jLIZLLL4 <= 100000) {
                                    put("load_fail_duration", jLIZLLL4);
                                }
                                long jLIZLLL5 = c1543000q99.LIZLLL(str2, "webstart", false);
                                if (jLIZLLL5 > 0 && jLIZLLL5 <= 100000) {
                                    put("web_page_start_duration", jLIZLLL5);
                                }
                                long jLIZLLL6 = c1543000q99.LIZLLL("webstart", "webfinish", false);
                                if (jLIZLLL6 > 0 && jLIZLLL6 <= 100000) {
                                    put("real_web_load_duration", jLIZLLL6);
                                }
                                long jLIZLLL7 = c1543000q99.LIZLLL(str2, "lynxstart", false);
                                if (jLIZLLL7 > 0 && jLIZLLL7 <= 100000) {
                                    put("lynx_load_start_duration", jLIZLLL7);
                                }
                                long jLIZLLL8 = c1543000q99.LIZLLL(str2, "lynxfinish", false);
                                if (jLIZLLL8 > 0 && jLIZLLL8 <= 100000) {
                                    put("lynx_first_screen_duration", jLIZLLL8);
                                }
                                long jLIZLLL9 = c1543000q99.LIZLLL("lynxstart", "lynxfinish", false);
                                if (jLIZLLL9 > 0 && jLIZLLL9 <= 100000) {
                                    put("real_lynx_load_duration", jLIZLLL9);
                                }
                                JSONObject jSONObject = c1543000q99.LIZJ;
                                if (jSONObject != null) {
                                    long jOptLong = jSONObject.optLong("first_page_layout", -1L);
                                    if (jOptLong > 0 && jOptLong <= 100000) {
                                        put("lynx_pref_layout_duration", jOptLong);
                                    }
                                }
                                long jLIZLLL10 = c1543000q99.LIZLLL(str2, BuildConfig.BUILD_TYPE, false);
                                if (jLIZLLL10 > 0 && jLIZLLL10 <= 100000) {
                                    put("init_release_duration", jLIZLLL10);
                                }
                                if (Intrinsics.areEqual(c1543000q99.LJJIFFI, "activity")) {
                                    long jLIZLLL11 = c1543000q99.LIZLLL(str2, "start", false);
                                    if (jLIZLLL11 > 0 && jLIZLLL11 <= 100000) {
                                        put("activity_launch_duration", jLIZLLL11);
                                    }
                                }
                            }
                        }.LIZIZ();
                        new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9B
                            @Override // X.AbstractC1516870pT0
                            public final String LIZ() {
                                return "rifle_exception";
                            }

                            @Override // X.AbstractC1516870pT0
                            public final void LIZIZ() {
                                super.LIZIZ();
                                C1543000q99 c1543000q992 = this.LIZ;
                                ((ArrayList) c1543000q992.LJI).clear();
                                ((ArrayList) c1543000q992.LJII).clear();
                                ((ArrayList) c1543000q992.LJIIIIZZ).clear();
                                ((ArrayList) c1543000q992.LJIIIZ).clear();
                                ((ArrayList) c1543000q992.LJIIJ).clear();
                                ((ArrayList) c1543000q992.LJIIJJI).clear();
                                ((ArrayList) c1543000q992.LJIIL).clear();
                            }

                            {
                                int iIntValue;
                                boolean z;
                                boolean z2;
                                boolean z3;
                                super(c1543000q99);
                                long jLJ = c1543000q99.LJ("failed", false);
                                if (jLJ > 0) {
                                    if (c1543000q99.LJ("created", false) > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    put("is_instance_created", z);
                                    long jLJ2 = c1543000q99.LJ("webstart", false);
                                    if (0 <= jLJ2 && jLJ >= jLJ2) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    put("is_web_started", z2);
                                    long jLJ3 = c1543000q99.LJ("lynxstart", false);
                                    if (0 <= jLJ3 && jLJ >= jLJ3) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    put("is_lynx_started", z3);
                                }
                                Throwable th = c1543000q99.LIZIZ;
                                String message = th != null ? th.getMessage() : null;
                                if (message != null && message.length() != 0) {
                                    if (message.length() < 100) {
                                        put("load_fail_msg", message);
                                    } else {
                                        Object objSubstring = message.substring(0, 100);
                                        Intrinsics.checkExpressionValueIsNotNull(objSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                        put("load_fail_msg", objSubstring);
                                    }
                                }
                                int i = c1543000q99.LJIILIIL;
                                if (i > 0 && i <= 100000) {
                                    put("web_render_process_gone_times", i);
                                }
                                List<Integer> list = c1543000q99.LJIIIIZZ;
                                if (!list.isEmpty()) {
                                    put("web_received_error_code", list.get(0).intValue());
                                }
                                List<Integer> list2 = c1543000q99.LJIIJ;
                                if (!list2.isEmpty()) {
                                    put("web_http_error_code", list2.get(0).intValue());
                                }
                                List<Integer> list3 = c1543000q99.LJIIL;
                                if (!list3.isEmpty()) {
                                    put("web_ssl_error_code", list3.get(0).intValue());
                                }
                                List<Integer> list4 = c1543000q99.LJI;
                                if (!list4.isEmpty()) {
                                    Integer num = list4.get(0);
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    put("lynx_error_code", iIntValue);
                                }
                                HashMap map = new HashMap();
                                put("web_received_error_count", ((ArrayList) c1543000q99.LJIIIIZZ).size());
                                put("web_ssl_error_count", ((ArrayList) c1543000q99.LJIIL).size());
                                put("web_http_error_count", ((ArrayList) c1543000q99.LJIIJ).size());
                                put("lynx_error_count", ((ArrayList) c1543000q99.LJI).size());
                                List<String> list5 = c1543000q99.LJII;
                                StringBuilder sb = new StringBuilder();
                                Iterator<String> it = list5.iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next());
                                    sb.append(" , ");
                                }
                                String string = sb.toString();
                                Intrinsics.checkExpressionValueIsNotNull(string, "session.lynxErrMsgList.f…ppend(\" , \")}).toString()");
                                if (string.length() > 1000) {
                                    String strSubstring = string.substring(0, 1000);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    map.put("lynx_err_msg", strSubstring);
                                } else {
                                    map.put("lynx_err_msg", string);
                                }
                                List<String> list6 = c1543000q99.LJIIIZ;
                                StringBuilder sb2 = new StringBuilder();
                                Iterator<String> it2 = list6.iterator();
                                while (it2.hasNext()) {
                                    sb2.append(it2.next());
                                    sb2.append(" , ");
                                }
                                String string2 = sb2.toString();
                                Intrinsics.checkExpressionValueIsNotNull(string2, "session.webReceivedError…ppend(\" , \")}).toString()");
                                if (string2.length() > 1000) {
                                    String strSubstring2 = string2.substring(0, 1000);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    map.put("web_err_msg", strSubstring2);
                                } else {
                                    map.put("web_err_msg", string2);
                                }
                                put(MiPushMessage.KEY_EXTRA, map);
                            }
                        }.LIZIZ();
                        new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9I
                            @Override // X.AbstractC1516870pT0
                            public final String LIZ() {
                                return "rifle_load_resource";
                            }

                            {
                                super(c1543000q99);
                                int size = ((ArrayList) c1543000q99.LJIJ).size();
                                if (size >= 0 && size <= 1000) {
                                    put("load_file_success", size);
                                }
                                int size2 = ((ArrayList) c1543000q99.LJIJI).size();
                                if (size2 >= 0 && size2 <= 1000) {
                                    put("load_file_fail", size2);
                                }
                                List<Uri> list = c1543000q99.LJIJI;
                                StringBuilder sb = new StringBuilder();
                                Iterator<Uri> it = list.iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next().toString());
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                String string = sb.toString();
                                if (string != null && string.length() > 0) {
                                    if (string.length() > 1000) {
                                        put("load_file_fail_uri", string.subSequence(0, 1000));
                                    } else {
                                        put("load_file_fail_uri", string);
                                    }
                                }
                                int size3 = ((ArrayList) c1543000q99.LJIJJ).size();
                                if (size3 >= 0 && size3 <= 1000) {
                                    put("download_file_success", size3);
                                }
                                int size4 = ((ArrayList) c1543000q99.LJIJJLI).size();
                                if (size4 >= 0 && size4 <= 1000) {
                                    put("download_file_fail", size4);
                                }
                                List<Integer> list2 = c1543000q99.LJIL;
                                if (list2 != null && (!list2.isEmpty())) {
                                    put("download_file_fail_err_code", list2);
                                }
                            }
                        }.LIZIZ();
                        break;
                    }
                }
                break;
            case 1278009010:
                if (str.equals("pre_render")) {
                    new AbstractC1543010q9A(c1543000q99) { // from class: X.0q9T
                        @Override // X.AbstractC1516870pT0
                        public final String LIZ() {
                            return "rifle_pre_render";
                        }

                        {
                            super(c1543000q99);
                            put("pre_render_status", c1543000q99.LIZ);
                            put("pre_render_duration", 0L);
                        }
                    }.LIZIZ();
                    break;
                }
                break;
        }
    }
}
