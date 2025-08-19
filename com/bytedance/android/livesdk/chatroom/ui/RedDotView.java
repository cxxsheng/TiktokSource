package com.bytedance.android.livesdk.chatroom.ui;

import X.C04QF;
import X.C0XNL;
import X.C1864507Bw;
import X.C1871607Ep;
import X.C274780Aj3;
import X.C289910BHu;
import X.C936980aNh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RedDotView extends AppCompatImageView {
    public static final /* synthetic */ int d = 0;
    public RedDotDelegate a;
    public boolean b;
    public boolean c;

    public final RedDotDelegate getRedDot() {
        return this.a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJIIJJI() {
        RedDotDelegate redDotDelegate = this.a;
        if (redDotDelegate != null) {
            PluginProperty<Boolean> pluginPropertyLIZLLL = redDotDelegate.LIZLLL();
            Boolean bool = Boolean.FALSE;
            pluginPropertyLIZLLL.getClass();
            C289910BHu.LJ(pluginPropertyLIZLLL, bool);
            PluginProperty<Integer> pluginProperty = redDotDelegate.e;
            if (pluginProperty != null) {
                C289910BHu.LJ(pluginProperty, 0);
            }
        }
    }

    public final boolean LIZJ() {
        boolean zLIZIZ;
        RedDotDelegate redDotDelegate;
        RedDotDelegate redDotDelegate2 = this.a;
        if (redDotDelegate2 != null) {
            zLIZIZ = redDotDelegate2.LIZIZ(false);
            if (!zLIZIZ) {
            }
            return zLIZIZ;
        }
        zLIZIZ = false;
        RedDotDelegate redDotDelegate3 = this.a;
        if (redDotDelegate3 != null && redDotDelegate3.LIZJ().c != 3 && (redDotDelegate = this.a) != null) {
            PluginProperty<Boolean> pluginPropertyLIZLLL = redDotDelegate.LIZLLL();
            Boolean bool = Boolean.TRUE;
            pluginPropertyLIZLLL.getClass();
            C289910BHu.LJ(pluginPropertyLIZLLL, bool);
        }
        return zLIZIZ;
    }

    public final void LJ() {
        String str;
        String str2;
        if (this.b) {
            RedDotDelegate redDotDelegate = this.a;
            if (redDotDelegate == null || redDotDelegate.LIZJ().c != 3) {
                RedDotDelegate redDotDelegate2 = this.a;
                if (redDotDelegate2 == null || (str = redDotDelegate2.LIZJ().a) == null) {
                    str = "";
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("spot_name", str));
                if (this.c) {
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("spot_title", "礼物");
                    if (this.c) {
                        str2 = "anchor";
                    } else {
                        str2 = "user";
                    }
                    pairArr[1] = TuplesKt.to("user_type", str2);
                    mapMapOf = MapsKt__MapsKt.plus(mapMapOf, MapsKt__MapsKt.mapOf(pairArr));
                }
                C04QF c04qfLJI = C936980aNh.LJI();
                if (c04qfLJI != null) {
                    c04qfLJI.sendLog("livesdk_room_spot_click", mapMapOf, C274780Aj3.class, C1871607Ep.LIZ);
                }
            }
            RedDotDelegate redDotDelegate3 = this.a;
            if (redDotDelegate3 != null) {
                PluginProperty<Boolean> pluginPropertyLIZLLL = redDotDelegate3.LIZLLL();
                Boolean bool = Boolean.TRUE;
                pluginPropertyLIZLLL.getClass();
                C289910BHu.LJ(pluginPropertyLIZLLL, bool);
            }
        }
    }

    public final void setAnchor(boolean z) {
        this.c = z;
    }

    public final void setRedDot(RedDotDelegate redDotDelegate) {
        this.a = redDotDelegate;
    }

    public final void setShowing(boolean z) {
        this.b = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.RedDotView", "com_bytedance_android_livesdk_chatroom_ui_RedDotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        String str;
        String str2;
        if (i == 0) {
            if (getVisibility() != 0) {
                RedDotDelegate redDotDelegate = this.a;
                if (redDotDelegate == null || redDotDelegate.LIZJ().c != 3) {
                    RedDotDelegate redDotDelegate2 = this.a;
                    if (redDotDelegate2 == null || (str = redDotDelegate2.LIZJ().a) == null) {
                        str = "";
                    }
                    Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("spot_name", str));
                    if (this.c) {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("spot_title", "礼物");
                        if (this.c) {
                            str2 = "anchor";
                        } else {
                            str2 = "user";
                        }
                        pairArr[1] = TuplesKt.to("user_type", str2);
                        mapMapOf = MapsKt__MapsKt.plus(mapMapOf, MapsKt__MapsKt.mapOf(pairArr));
                    }
                    C04QF c04qfLJI = C936980aNh.LJI();
                    if (c04qfLJI != null) {
                        c04qfLJI.sendLog("livesdk_room_spot_show", mapMapOf, C274780Aj3.class, C1871607Ep.LIZ);
                    }
                }
                RedDotDelegate redDotDelegate3 = this.a;
                if (redDotDelegate3 != null) {
                    redDotDelegate3.LJ();
                }
                this.b = true;
            }
        } else {
            RedDotDelegate redDotDelegate4 = this.a;
            if (redDotDelegate4 != null) {
                redDotDelegate4.f = false;
            }
            this.b = false;
        }
        super.setVisibility(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final RedDotDelegate LJIIJ(RedDotDelegate dot, Boolean bool) {
        Intrinsics.checkNotNullParameter(dot, "dot");
        this.a = dot;
        boolean zBooleanValue = false;
        dot.f = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.c = zBooleanValue;
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundResource(R.drawable.__res_0x7f086b38);
    }

    public final RedDotDelegate LJIIIIZZ(RedDot redDot, TreeSet<RedDotDelegate> treeSet, Function0<Boolean> function0, Boolean bool) {
        boolean zBooleanValue;
        if (redDot == null) {
            return null;
        }
        if (this.a == null) {
            RedDotDelegate redDotDelegate = C1864507Bw.LIZJ(redDot, function0);
            this.a = redDotDelegate;
            if (treeSet != null) {
                Intrinsics.checkNotNull(redDotDelegate);
                Intrinsics.checkNotNullParameter(redDotDelegate, "redDotDelegate");
                treeSet.add(redDotDelegate);
                redDotDelegate.b = treeSet;
            }
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.c = zBooleanValue;
        RedDotDelegate redDotDelegate2 = this.a;
        if (redDotDelegate2 != null) {
            redDotDelegate2.f = false;
        }
        return redDotDelegate2;
    }
}
