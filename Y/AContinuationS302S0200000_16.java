package Y;

import O.O;
import X.C0RPG;
import X.C0RPJ;
import X.C0RPQ;
import X.C2317371Fga;
import X.C690140QvR;
import X.C699370ROq;
import X.InterfaceC688470Qsk;
import X.InterfaceC702020RYv;
import X.ViewOnClickListenerC702000RYt;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloadConfig;
import com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloader;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AContinuationS302S0200000_16 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task<Boolean> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS302S0200000_16 aContinuationS302S0200000_16, Task task) {
        boolean z;
        if (((Boolean) task.getResult()).booleanValue()) {
            ((C699370ROq) aContinuationS302S0200000_16.l0).LIZ((C0RPQ) aContinuationS302S0200000_16.l1);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object then$1(AContinuationS302S0200000_16 aContinuationS302S0200000_16, Task task) {
        if (!EffectMemoryPreloadConfig.LIZ().getEnableNotStartPreloadWhenFastSwitch() || Intrinsics.areEqual(((EffectMemoryPreloader) aContinuationS302S0200000_16.l0).LJI, C0RPJ.LIZ)) {
            ((EffectMemoryPreloader) aContinuationS302S0200000_16.l0).LJI(C0RPG.LIZ);
            ((Function0) aContinuationS302S0200000_16.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS302S0200000_16 aContinuationS302S0200000_16, Task task) {
        if (task.isCompleted()) {
            Boolean bool = (Boolean) task.getResult();
            InterfaceC688470Qsk interfaceC688470Qsk = C2317371Fga.LJIIZILJ;
            Intrinsics.checkNotNull(bool);
            interfaceC688470Qsk.LJII(bool.booleanValue());
            LiveBottomTabMob liveBottomTabMob = (LiveBottomTabMob) aContinuationS302S0200000_16.l0;
            boolean zBooleanValue = bool.booleanValue();
            liveBottomTabMob.getClass();
            if (!zBooleanValue) {
                C690140QvR.LIZIZ(liveBottomTabMob, new ALambdaS192S1100000_16(liveBottomTabMob, "api", 6));
            }
            if (C2317371Fga.LJIIZILJ.supportLive()) {
                ((Function0) aContinuationS302S0200000_16.l1).invoke();
                ((LiveBottomTabMob) aContinuationS302S0200000_16.l0).LIZ();
                return null;
            }
            return null;
        }
        LiveBottomTabMob liveBottomTabMob2 = (LiveBottomTabMob) aContinuationS302S0200000_16.l0;
        liveBottomTabMob2.getClass();
        C690140QvR.LIZIZ(liveBottomTabMob2, new ALambdaS192S1100000_16(liveBottomTabMob2, "api", 6));
        return null;
    }

    public static final Object then$3(AContinuationS302S0200000_16 aContinuationS302S0200000_16, Task task) {
        InterfaceC702020RYv interfaceC702020RYv;
        String nickname;
        Object objCreateFailure;
        SimpleDraweeView simpleDraweeView;
        String uniqueId;
        String str;
        String str2;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isCancelled() && !task.isFaulted()) {
            interfaceC702020RYv = (InterfaceC702020RYv) task.getResult();
        } else {
            interfaceC702020RYv = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).k.get(((Effect) aContinuationS302S0200000_16.l1).getDesignerId());
        }
        if (Intrinsics.areEqual((Effect) aContinuationS302S0200000_16.l1, ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).l)) {
            if (interfaceC702020RYv == null) {
                LinearLayout linearLayout = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).g;
                Intrinsics.checkNotNull(linearLayout);
                linearLayout.setVisibility(8);
                Function1<Boolean, Unit> function1 = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).f;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            } else {
                LinearLayout linearLayout2 = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).g;
                Intrinsics.checkNotNull(linearLayout2);
                linearLayout2.setVisibility(0);
                ViewOnClickListenerC702000RYt viewOnClickListenerC702000RYt = (ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0;
                if (viewOnClickListenerC702000RYt.b) {
                    LinearLayout linearLayout3 = viewOnClickListenerC702000RYt.o;
                    Intrinsics.checkNotNull(linearLayout3);
                    linearLayout3.setVisibility(0);
                }
                SimpleDraweeView simpleDraweeView2 = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).f2080m;
                if (simpleDraweeView2 != null) {
                    UrlModel iconUrl = ((Effect) aContinuationS302S0200000_16.l1).getIconUrl();
                    if (iconUrl != null && (urlList = iconUrl.getUrlList()) != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                    } else {
                        str2 = null;
                    }
                    AVFrescoHelper.bindImage(simpleDraweeView2, str2);
                }
                StyleTextView styleTextView = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).n;
                if (styleTextView != null) {
                    Effect effect = (Effect) aContinuationS302S0200000_16.l1;
                    Intrinsics.checkNotNull(styleTextView);
                    styleTextView.setText(effect.getName());
                }
                if (((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).d && interfaceC702020RYv.getNickname().length() > 4) {
                    new StringBuilder();
                    String nickname2 = interfaceC702020RYv.getNickname();
                    Intrinsics.checkNotNullExpressionValue(nickname2, "getNickname(...)");
                    String strSubstring = nickname2.substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    nickname = O.C(strSubstring, "...");
                } else {
                    nickname = interfaceC702020RYv.getNickname();
                }
                TextView textView = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).i;
                Intrinsics.checkNotNull(textView);
                textView.setText(nickname);
                ViewOnClickListenerC702000RYt viewOnClickListenerC702000RYt2 = (ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0;
                if (viewOnClickListenerC702000RYt2.b) {
                    SimpleDraweeView simpleDraweeView3 = viewOnClickListenerC702000RYt2.h;
                    if (simpleDraweeView3 != null) {
                        simpleDraweeView3.setVisibility(8);
                    }
                    Function1<Boolean, Unit> function12 = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).f;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                } else {
                    SimpleDraweeView simpleDraweeView4 = viewOnClickListenerC702000RYt2.h;
                    if (simpleDraweeView4 != null) {
                        simpleDraweeView4.setVisibility(0);
                    }
                    try {
                        AVFrescoHelper.bindImage(((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).h, interfaceC702020RYv.getAvatarThumb());
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.pa.extrainfo.DesignerInfoHandler$onShowInfoIfNeeded$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    ViewOnClickListenerC702000RYt viewOnClickListenerC702000RYt3 = (ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0;
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && viewOnClickListenerC702000RYt3.e.invoke() != null && (simpleDraweeView = viewOnClickListenerC702000RYt3.h) != null) {
                        simpleDraweeView.setImageDrawable(viewOnClickListenerC702000RYt3.e.invoke());
                    }
                    Function1<Boolean, Unit> function13 = ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).f;
                    if (function13 != null) {
                        function13.invoke(Boolean.TRUE);
                    }
                }
                ViewOnClickListenerC702000RYt viewOnClickListenerC702000RYt4 = (ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0;
                if (viewOnClickListenerC702000RYt4.a) {
                    TextView textView2 = viewOnClickListenerC702000RYt4.i;
                    Intrinsics.checkNotNull(textView2);
                    if (TextUtils.isEmpty(interfaceC702020RYv.getUniqueId())) {
                        if (interfaceC702020RYv.getShortId() == null) {
                            uniqueId = "";
                            textView2.setText(uniqueId);
                        } else {
                            uniqueId = interfaceC702020RYv.getShortId();
                            str = "getShortId(...)";
                        }
                    } else {
                        uniqueId = interfaceC702020RYv.getUniqueId();
                        str = "getUniqueId(...)";
                    }
                    Intrinsics.checkNotNullExpressionValue(uniqueId, str);
                    textView2.setText(uniqueId);
                }
                ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).k.put(((Effect) aContinuationS302S0200000_16.l1).getDesignerId(), interfaceC702020RYv);
            }
        } else {
            ((ViewOnClickListenerC702000RYt) aContinuationS302S0200000_16.l0).k.put(((Effect) aContinuationS302S0200000_16.l1).getDesignerId(), interfaceC702020RYv);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS302S0200000_16(Object obj, LiveBottomTabMob liveBottomTabMob, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = liveBottomTabMob;
    }
}
