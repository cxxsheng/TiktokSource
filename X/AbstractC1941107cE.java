package X;

import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07cE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1941107cE {
    public static final SparseArray<C1940907cC> LJ = new SparseArray<>();
    public final C1940907cC LIZ;
    public final NewToolbarButtonConstants LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public AbstractC1941107cE() {
        this(null, null, 7);
    }

    public void LIZ(ToolbarButton toolbarButton) {
    }

    public void LIZIZ(ToolbarButton toolbarButton) {
    }

    public C078W LIZLLL(C1888507Lc button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return null;
    }

    public C078W LJ(C1888507Lc button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return null;
    }

    public C078W LJFF(C1888507Lc button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return null;
    }

    public C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(button, "button");
        return null;
    }

    public abstract C1940907cC LJIIIZ();

    public abstract NewToolbarButtonConstants LJIIJ();

    public void LJIILIIL(boolean z) {
    }

    public boolean LJIILJJIL() {
        return this instanceof C1939207bv;
    }

    public void LJIILL() {
    }

    public boolean LJIIL() {
        NewCommonSlotOpt.LIZ.getClass();
        return LiveInfraSettingKeys.LIVE_NEW_TOOLBAR_FUNCTION_CHANGE.getValue().LIZIZ();
    }

    public final ToolbarButton LJIIJJI(boolean z, boolean z2) {
        C1940907cC c1940907cC = (C1940907cC) this.LIZJ.getValue();
        if (z) {
            if (z2) {
                return c1940907cC.LIZLLL;
            }
            return c1940907cC.LIZJ;
        }
        if (z2) {
            return c1940907cC.LIZIZ;
        }
        return c1940907cC.LIZ;
    }

    public String LJIIIIZZ(boolean z, boolean z2) {
        String str;
        String str2;
        String str3 = LJIIJ().LIZJ;
        if (TextUtils.isEmpty(str3)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        if (z) {
            str = "_More";
        } else {
            str = "_Toolbar";
        }
        sb.append(str);
        if (z2) {
            str2 = "_Anchor";
        } else {
            str2 = "_Audience";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public boolean LIZJ(C1888507Lc button, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (LJII(button, z, Boolean.valueOf(z2)) != null) {
            return true;
        }
        return false;
    }

    public final C078W LJII(C1888507Lc button, boolean z, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(button, "button");
        if (button.LJIIL) {
            return new C078W() { // from class: X.06P4
                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                }

                @Override // X.C078W
                public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z2) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
                }

                @Override // X.C078W
                public final /* synthetic */ RedDot q() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final void setAlpha(float f) {
                }

                @Override // X.C078W
                public final /* synthetic */ boolean showRedDot() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C06P4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C06P4 c06p4, View view) {
                    String simpleName;
                    c06p4.getClass();
                    ToastUtil.centerToast("资源加载中,请稍后点击~");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c06p4.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.dy.QuickLoadBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_dynamic_QuickLoadBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C078W c078wLJI = LJI(button, z, zBooleanValue);
        if (c078wLJI != null) {
            return c078wLJI;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (z) {
                return LIZLLL(button);
            }
            return LJ(button);
        }
        if (z) {
            return null;
        }
        return LJFF(button);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1941107cE(C1932407ap c1932407ap, NewToolbarButtonConstants newToolbarButtonConstants, int i) {
        c1932407ap = (i & 2) != 0 ? null : c1932407ap;
        newToolbarButtonConstants = (i & 4) != 0 ? null : newToolbarButtonConstants;
        this.LIZ = c1932407ap;
        this.LIZIZ = newToolbarButtonConstants;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 282));
        this.LIZJ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 281));
        this.LIZLLL = lazy2;
        int id = ((NewToolbarButtonConstants) lazy2.getValue()).getId();
        Object rule = lazy.getValue();
        Intrinsics.checkNotNullParameter(rule, "rule");
        LJ.put(id, rule);
    }
}
