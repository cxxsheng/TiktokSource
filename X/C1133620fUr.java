package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133620fUr extends AbstractC1133610fUq implements InterfaceC1128600fMl {
    public String c;
    public String d;
    public String e;
    public final ArrayList<String> f;
    public final TransmitHandler g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133620fUr(InterfaceC1126290fJ2 pContext) {
        super(pContext);
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        this.f = CollectionsKt__CollectionsKt.arrayListOf("main_float_pendant", "detail_float_pendant");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PopoverComponent_<init>_handler");
        this.g = transmitHandler;
    }

    @Override // X.InterfaceC1128600fMl
    public final void LJJJJLL(C1132960fTn c1132960fTn, int i, InterfaceC1134090fVc interfaceC1134090fVc) {
        String strLJII;
        int iIntValue;
        C1126490fJM c1126490fJMLJFF;
        Integer numLIZJ;
        InterfaceC1134030fVW interfaceC1134030fVW = (InterfaceC1134030fVW) this.a.LJJ(InterfaceC1134030fVW.class);
        if (c1132960fTn != null) {
            C1132930fTk c1132930fTkLJIIJJI = c1132960fTn.LJIIJJI();
            if (c1132930fTkLJIIJJI != null) {
                strLJII = c1132930fTkLJIIJJI.LJII();
            } else {
                strLJII = null;
            }
            if (c1132960fTn != null && (c1126490fJMLJFF = c1132960fTn.LJFF()) != null && (numLIZJ = c1126490fJMLJFF.LIZJ()) != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 3;
            }
            long j = iIntValue * 1000;
            if (strLJII != null && strLJII.length() > 0) {
                if (i != 3 && i != 5) {
                    if (i != 48) {
                        if (i == 80 && interfaceC1134030fVW != null) {
                            interfaceC1134030fVW.LLJ(strLJII, j, interfaceC1134090fVc);
                            return;
                        }
                        return;
                    }
                    if (interfaceC1134030fVW == null) {
                        return;
                    }
                    interfaceC1134030fVW.LLJILLL(strLJII, j, "", interfaceC1134090fVc);
                    return;
                }
                if (interfaceC1134030fVW == null) {
                    return;
                }
                interfaceC1134030fVW.LLLLZLLIL(strLJII, j, interfaceC1134090fVc);
            }
        }
    }

    @Override // X.InterfaceC1128600fMl
    public final boolean anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str3 = this.c;
        if (TextUtils.isEmpty(str3) || !CollectionsKt___CollectionsKt.contains(this.f, str)) {
            return false;
        }
        originEvent.put("positions", str3);
        if (!originEvent.has("targetPosition")) {
            originEvent.put("targetPosition", 1);
        }
        if (!TextUtils.isEmpty(this.d)) {
            originEvent.put("mobile_entrance_task_type", this.d);
        }
        if (!TextUtils.isEmpty(this.d)) {
            if (str2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("&mobile_entrance_task_type=");
                sb.append(this.d);
                str2 = StringBuilderCache.release(sb);
            } else {
                str2 = null;
            }
        }
        callback.invoke(str2, originEvent);
        String str4 = this.e;
        HashMap map = new HashMap();
        if (str4 == null) {
            str4 = "";
        }
        map.put("pop_status", str4);
        TrackerAttributionWrapper.LIZJ("read_progress_bar_side_pop_click", "com.ss.android.ugc.pendant_base.presenter.PopoverComponent", "com.ss.android.ugc.pendant_base.presenter.PopoverComponent", "eventPopoverClick", "(Ljava/lang/String;)Z", "0", map);
        return true;
    }

    @Override // X.InterfaceC1128600fMl
    public final boolean LLILLIZIL(String text, final long j, final String str, final String str2, final String str3, String bgColor, final InterfaceC1134090fVc interfaceC1134090fVc) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        InterfaceC1134030fVW interfaceC1134030fVW = (InterfaceC1134030fVW) this.a.LJJ(InterfaceC1134030fVW.class);
        if (interfaceC1134030fVW != null) {
            interfaceC1134030fVW.LLJILLL(text, j, bgColor, new InterfaceC1134090fVc() { // from class: X.0fV0
                @Override // X.InterfaceC1134090fVc
                public final void LJIILL() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LJIILL();
                    }
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZIZ() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LIZIZ();
                    }
                    C1133620fUr c1133620fUr = this;
                    c1133620fUr.c = null;
                    c1133620fUr.d = null;
                    c1133620fUr.e = null;
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZJ() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LIZJ();
                    }
                    C1133620fUr c1133620fUr = this;
                    c1133620fUr.c = null;
                    c1133620fUr.d = null;
                    c1133620fUr.e = null;
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZ() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LIZ();
                    }
                    C1133620fUr c1133620fUr = this;
                    c1133620fUr.c = str;
                    c1133620fUr.d = str2;
                    String str4 = str3;
                    c1133620fUr.e = str4;
                    HashMap map = new HashMap();
                    if (str4 == null) {
                        str4 = "";
                    }
                    map.put("pop_status", str4);
                    TrackerAttributionWrapper.LIZJ("read_progress_bar_side_pop_show", "com.ss.android.ugc.pendant_base.presenter.PopoverComponent", "com.ss.android.ugc.pendant_base.presenter.PopoverComponent", "eventPopoverShow", "(Ljava/lang/String;)Z", "0", map);
                    QmiHandler.removeCallbacksAndMessages2(this.g, null);
                    final C1133620fUr c1133620fUr2 = this;
                    c1133620fUr2.g.postDelayed(new Runnable() { // from class: X.0fVQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1133620fUr c1133620fUr3 = c1133620fUr2;
                            c1133620fUr3.c = null;
                            c1133620fUr3.d = null;
                            c1133620fUr3.e = null;
                        }
                    }, j + LivePhotoEditExperiments.DEFAULT);
                }
            });
            return true;
        }
        if (interfaceC1134090fVc != null) {
            interfaceC1134090fVc.LIZJ();
            return false;
        }
        return false;
    }
}
