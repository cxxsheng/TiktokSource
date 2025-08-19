package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.view.JsonRecyclerView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.08Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2171608Vz extends C08W1<C08W0> {
    public final JSONObject a;
    public final JSONArray b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int length;
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            if (jSONObject.names() == null) {
                return 2;
            }
            length = this.a.names().length();
        } else {
            JSONArray jSONArray = this.b;
            if (jSONArray != null) {
                length = jSONArray.length();
            } else {
                return 0;
            }
        }
        return length + 2;
    }

    public C2171608Vz(JSONObject jSONObject) {
        this.a = jSONObject;
        if (jSONObject != null) {
        } else {
            throw new IllegalArgumentException("jsonObject can not be null.");
        }
    }

    public C2171608Vz(String str) throws JSONException {
        try {
            Object objNextValue = new JSONTokener(str).nextValue();
            if (objNextValue != null) {
                if (objNextValue instanceof JSONObject) {
                    this.a = (JSONObject) objNextValue;
                    return;
                } else if (objNextValue instanceof JSONArray) {
                    this.b = (JSONArray) objNextValue;
                    return;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.jso36", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        throw new IllegalArgumentException("jsonStr is illegal.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C08W0(new C2171308Vw(viewGroup.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2171308Vw c2171308Vw = ((C08W0) viewHolder).a;
        c2171308Vw.setTextSize(JsonRecyclerView.getTextSizeDp());
        c2171308Vw.setRightColor(-11905697);
        if (this.a != null) {
            if (i == 0) {
                c2171308Vw.LIZJ();
                c2171308Vw.LIZIZ();
                c2171308Vw.LJFF("{");
                return;
            } else if (i == getItemCount() - 1) {
                c2171308Vw.LIZJ();
                c2171308Vw.LIZIZ();
                c2171308Vw.LJFF("}");
                return;
            } else {
                if (this.a.names() == null) {
                    return;
                }
                String strOptString = this.a.names().optString(i - 1);
                Object objOpt = this.a.opt(strOptString);
                if (i < getItemCount() - 2) {
                    LLLLIL(strOptString, objOpt, c2171308Vw, true, 1);
                } else {
                    LLLLIL(strOptString, objOpt, c2171308Vw, false, 1);
                }
            }
        }
        if (this.b == null) {
            return;
        }
        if (i == 0) {
            c2171308Vw.LIZJ();
            c2171308Vw.LIZIZ();
            c2171308Vw.LJFF("[");
        } else {
            if (i == getItemCount() - 1) {
                c2171308Vw.LIZJ();
                c2171308Vw.LIZIZ();
                c2171308Vw.LJFF("]");
                return;
            }
            Object objOpt2 = this.b.opt(i - 1);
            if (i < getItemCount() - 2) {
                c2171308Vw.LJ(new SpannableStringBuilder(C2171508Vy.LIZ(1)));
                LLLLJI(objOpt2, c2171308Vw, true, 1);
            } else {
                c2171308Vw.LJ(new SpannableStringBuilder(C2171508Vy.LIZ(1)));
                LLLLJI(objOpt2, c2171308Vw, false, 1);
            }
        }
    }

    public final void LLLLJI(final Object obj, final C2171308Vw c2171308Vw, final boolean z, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (obj instanceof Number) {
            spannableStringBuilder.append((CharSequence) obj.toString());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-14308638), 0, spannableStringBuilder.length(), 33);
        } else if (obj instanceof Boolean) {
            spannableStringBuilder.append((CharSequence) obj.toString());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-425344), 0, spannableStringBuilder.length(), 33);
        } else if (obj instanceof JSONObject) {
            c2171308Vw.LIZLLL(true);
            spannableStringBuilder.append((CharSequence) "Object{...}");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11905697), 0, spannableStringBuilder.length(), 33);
            final int i2 = 1 + i;
            c2171308Vw.setIconClickListener(new View.OnClickListener(obj, c2171308Vw, z, i2) { // from class: X.08Vx
                public final Object a;
                public final C2171308Vw b;
                public final boolean c;
                public final int d;
                public boolean e = true;
                public final boolean f;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2171408Vx.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2171408Vx viewOnClickListenerC2171408Vx, View view) {
                    int i3;
                    String simpleName;
                    String str;
                    JSONArray jSONArrayNames;
                    String str2;
                    String str3;
                    boolean z2;
                    boolean z3;
                    if (viewOnClickListenerC2171408Vx.b.getChildCount() == 1) {
                        viewOnClickListenerC2171408Vx.e = false;
                        viewOnClickListenerC2171408Vx.b.LIZLLL(false);
                        C2171308Vw c2171308Vw2 = viewOnClickListenerC2171408Vx.b;
                        c2171308Vw2.setTag(c2171308Vw2.getRightText());
                        C2171308Vw c2171308Vw3 = viewOnClickListenerC2171408Vx.b;
                        if (viewOnClickListenerC2171408Vx.f) {
                            str = "[";
                        } else {
                            str = "{";
                        }
                        c2171308Vw3.LJFF(str);
                        if (viewOnClickListenerC2171408Vx.f) {
                            jSONArrayNames = (JSONArray) viewOnClickListenerC2171408Vx.a;
                        } else {
                            jSONArrayNames = ((JSONObject) viewOnClickListenerC2171408Vx.a).names();
                        }
                        for (int i4 = 0; jSONArrayNames != null && i4 < jSONArrayNames.length(); i4++) {
                            C2171308Vw c2171308Vw4 = new C2171308Vw(viewOnClickListenerC2171408Vx.b.getContext());
                            c2171308Vw4.setTextSize(JsonRecyclerView.getTextSizeDp());
                            c2171308Vw4.setRightColor(-11905697);
                            Object objOpt = jSONArrayNames.opt(i4);
                            if (viewOnClickListenerC2171408Vx.f) {
                                C2171608Vz c2171608Vz = viewOnClickListenerC2171408Vx.g;
                                if (i4 < jSONArrayNames.length() - 1) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                int i5 = viewOnClickListenerC2171408Vx.d;
                                c2171608Vz.getClass();
                                c2171308Vw4.LJ(new SpannableStringBuilder(C2171508Vy.LIZ(i5)));
                                c2171608Vz.LLLLJI(objOpt, c2171308Vw4, z3, i5);
                            } else {
                                C2171608Vz c2171608Vz2 = viewOnClickListenerC2171408Vx.g;
                                String str4 = (String) objOpt;
                                Object objOpt2 = ((JSONObject) viewOnClickListenerC2171408Vx.a).opt(str4);
                                if (i4 < jSONArrayNames.length() - 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c2171608Vz2.LLLLIL(str4, objOpt2, c2171308Vw4, z2, viewOnClickListenerC2171408Vx.d);
                            }
                            viewOnClickListenerC2171408Vx.b.LIZ(c2171308Vw4);
                        }
                        C2171308Vw c2171308Vw5 = new C2171308Vw(viewOnClickListenerC2171408Vx.b.getContext());
                        c2171308Vw5.setTextSize(JsonRecyclerView.getTextSizeDp());
                        c2171308Vw5.setRightColor(-11905697);
                        StringBuilder sb = new StringBuilder(C2171508Vy.LIZ(viewOnClickListenerC2171408Vx.d - 1));
                        if (viewOnClickListenerC2171408Vx.f) {
                            str2 = "]";
                        } else {
                            str2 = "}";
                        }
                        sb.append(str2);
                        if (viewOnClickListenerC2171408Vx.c) {
                            str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                        } else {
                            str3 = "";
                        }
                        sb.append(str3);
                        c2171308Vw5.LJFF(sb);
                        viewOnClickListenerC2171408Vx.b.LIZ(c2171308Vw5);
                        viewOnClickListenerC2171408Vx.b.requestLayout();
                        viewOnClickListenerC2171408Vx.b.invalidate();
                    } else {
                        CharSequence rightText = viewOnClickListenerC2171408Vx.b.getRightText();
                        C2171308Vw c2171308Vw6 = viewOnClickListenerC2171408Vx.b;
                        c2171308Vw6.LJFF((CharSequence) c2171308Vw6.getTag());
                        viewOnClickListenerC2171408Vx.b.setTag(rightText);
                        viewOnClickListenerC2171408Vx.b.LIZLLL(!viewOnClickListenerC2171408Vx.e);
                        for (int i6 = 1; i6 < viewOnClickListenerC2171408Vx.b.getChildCount(); i6++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewOnClickListenerC2171408Vx.b, i6);
                            if (viewOnClickListenerC2171408Vx.e) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i3);
                        }
                        viewOnClickListenerC2171408Vx.e = !viewOnClickListenerC2171408Vx.e;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC2171408Vx.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.JsonViewerAdapter$JsonItemClickListener", "com_ss_android_ugc_aweme_view_JsonViewerAdapter$JsonItemClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    this.a = obj;
                    this.b = c2171308Vw;
                    this.c = z;
                    this.d = i2;
                    this.f = obj != null && (obj instanceof JSONArray);
                }
            });
        } else if (obj instanceof JSONArray) {
            c2171308Vw.LIZLLL(true);
            spannableStringBuilder.append((CharSequence) "Array[").append((CharSequence) String.valueOf(((JSONArray) obj).length())).append((CharSequence) "]");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11905697), 0, 6, 33);
            int i3 = length - 1;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-14308638), 6, i3, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11905697), i3, length, 33);
            final int i4 = 1 + i;
            c2171308Vw.setIconClickListener(new View.OnClickListener(obj, c2171308Vw, z, i4) { // from class: X.08Vx
                public final Object a;
                public final C2171308Vw b;
                public final boolean c;
                public final int d;
                public boolean e = true;
                public final boolean f;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2171408Vx.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2171408Vx viewOnClickListenerC2171408Vx, View view) {
                    int i32;
                    String simpleName;
                    String str;
                    JSONArray jSONArrayNames;
                    String str2;
                    String str3;
                    boolean z2;
                    boolean z3;
                    if (viewOnClickListenerC2171408Vx.b.getChildCount() == 1) {
                        viewOnClickListenerC2171408Vx.e = false;
                        viewOnClickListenerC2171408Vx.b.LIZLLL(false);
                        C2171308Vw c2171308Vw2 = viewOnClickListenerC2171408Vx.b;
                        c2171308Vw2.setTag(c2171308Vw2.getRightText());
                        C2171308Vw c2171308Vw3 = viewOnClickListenerC2171408Vx.b;
                        if (viewOnClickListenerC2171408Vx.f) {
                            str = "[";
                        } else {
                            str = "{";
                        }
                        c2171308Vw3.LJFF(str);
                        if (viewOnClickListenerC2171408Vx.f) {
                            jSONArrayNames = (JSONArray) viewOnClickListenerC2171408Vx.a;
                        } else {
                            jSONArrayNames = ((JSONObject) viewOnClickListenerC2171408Vx.a).names();
                        }
                        for (int i42 = 0; jSONArrayNames != null && i42 < jSONArrayNames.length(); i42++) {
                            C2171308Vw c2171308Vw4 = new C2171308Vw(viewOnClickListenerC2171408Vx.b.getContext());
                            c2171308Vw4.setTextSize(JsonRecyclerView.getTextSizeDp());
                            c2171308Vw4.setRightColor(-11905697);
                            Object objOpt = jSONArrayNames.opt(i42);
                            if (viewOnClickListenerC2171408Vx.f) {
                                C2171608Vz c2171608Vz = viewOnClickListenerC2171408Vx.g;
                                if (i42 < jSONArrayNames.length() - 1) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                int i5 = viewOnClickListenerC2171408Vx.d;
                                c2171608Vz.getClass();
                                c2171308Vw4.LJ(new SpannableStringBuilder(C2171508Vy.LIZ(i5)));
                                c2171608Vz.LLLLJI(objOpt, c2171308Vw4, z3, i5);
                            } else {
                                C2171608Vz c2171608Vz2 = viewOnClickListenerC2171408Vx.g;
                                String str4 = (String) objOpt;
                                Object objOpt2 = ((JSONObject) viewOnClickListenerC2171408Vx.a).opt(str4);
                                if (i42 < jSONArrayNames.length() - 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c2171608Vz2.LLLLIL(str4, objOpt2, c2171308Vw4, z2, viewOnClickListenerC2171408Vx.d);
                            }
                            viewOnClickListenerC2171408Vx.b.LIZ(c2171308Vw4);
                        }
                        C2171308Vw c2171308Vw5 = new C2171308Vw(viewOnClickListenerC2171408Vx.b.getContext());
                        c2171308Vw5.setTextSize(JsonRecyclerView.getTextSizeDp());
                        c2171308Vw5.setRightColor(-11905697);
                        StringBuilder sb = new StringBuilder(C2171508Vy.LIZ(viewOnClickListenerC2171408Vx.d - 1));
                        if (viewOnClickListenerC2171408Vx.f) {
                            str2 = "]";
                        } else {
                            str2 = "}";
                        }
                        sb.append(str2);
                        if (viewOnClickListenerC2171408Vx.c) {
                            str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                        } else {
                            str3 = "";
                        }
                        sb.append(str3);
                        c2171308Vw5.LJFF(sb);
                        viewOnClickListenerC2171408Vx.b.LIZ(c2171308Vw5);
                        viewOnClickListenerC2171408Vx.b.requestLayout();
                        viewOnClickListenerC2171408Vx.b.invalidate();
                    } else {
                        CharSequence rightText = viewOnClickListenerC2171408Vx.b.getRightText();
                        C2171308Vw c2171308Vw6 = viewOnClickListenerC2171408Vx.b;
                        c2171308Vw6.LJFF((CharSequence) c2171308Vw6.getTag());
                        viewOnClickListenerC2171408Vx.b.setTag(rightText);
                        viewOnClickListenerC2171408Vx.b.LIZLLL(!viewOnClickListenerC2171408Vx.e);
                        for (int i6 = 1; i6 < viewOnClickListenerC2171408Vx.b.getChildCount(); i6++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewOnClickListenerC2171408Vx.b, i6);
                            if (viewOnClickListenerC2171408Vx.e) {
                                i32 = 0;
                            } else {
                                i32 = 8;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i32);
                        }
                        viewOnClickListenerC2171408Vx.e = !viewOnClickListenerC2171408Vx.e;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC2171408Vx.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.JsonViewerAdapter$JsonItemClickListener", "com_ss_android_ugc_aweme_view_JsonViewerAdapter$JsonItemClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    this.a = obj;
                    this.b = c2171308Vw;
                    this.c = z;
                    this.d = i4;
                    this.f = obj != null && (obj instanceof JSONArray);
                }
            });
        } else if (obj instanceof String) {
            c2171308Vw.LIZIZ();
            spannableStringBuilder.append((CharSequence) "\"").append((CharSequence) obj.toString()).append((CharSequence) "\"");
            if (obj.toString().startsWith("http")) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-12929718), 0, 1, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-10038571), 1, spannableStringBuilder.length() - 1, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-12929718), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-12929718), 0, spannableStringBuilder.length(), 33);
            }
        } else if (spannableStringBuilder.length() == 0 || obj == null) {
            c2171308Vw.LIZIZ();
            spannableStringBuilder.append((CharSequence) "null");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1091275), 0, spannableStringBuilder.length(), 33);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        c2171308Vw.LJFF(spannableStringBuilder);
    }

    public final void LLLLIL(String str, Object obj, C2171308Vw c2171308Vw, boolean z, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C2171508Vy.LIZ(i));
        spannableStringBuilder.append((CharSequence) "\"").append((CharSequence) str).append((CharSequence) "\"").append((CharSequence) Constants.COLON_SEPARATOR);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-7198823), 0, spannableStringBuilder.length() - 1, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-11905697), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        c2171308Vw.LJ(spannableStringBuilder);
        LLLLJI(obj, c2171308Vw, z, i);
    }
}
