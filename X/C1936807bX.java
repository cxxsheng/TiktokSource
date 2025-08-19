package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1936807bX extends C1937707bg implements Observer<KVData> {
    public final IExternalButton b;
    public DataCenter c;
    public View d;
    public boolean e;

    public final void LIZIZ() {
        final View view = this.d;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.setClipChildren(false);
            if (viewGroup.getChildCount() > 0 && !LIZJ(viewGroup)) {
                LIZIZ();
            }
            View view2 = this.b.getView();
            this.b.onViewWillAttach(C1937707bg.LIZ(view));
            ViewGroup viewGroup2 = (ViewGroup) view;
            if (LIZJ(viewGroup2)) {
                this.b.getView().setAlpha(0.0f);
            }
            viewGroup2.addView(view2);
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.07bb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onViewAttached(C1937707bg.LIZ(view));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1936807bX(IExternalButton ext) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.b = ext;
    }

    public final boolean LIZJ(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() != 1 || !(viewGroup.getChildAt(0).getTag() instanceof String) || !Intrinsics.areEqual("skin_animation_view", viewGroup.getChildAt(0).getTag())) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -414927467 && key.equals("data_audience_interact_game")) {
            if (kVData.getData() == null) {
                C1673506aA.LJFF().LJ(ToolbarButton.GAME_GUESS.extended());
            }
            DataCenter dataCenter = this.c;
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) Boolean.FALSE)) != null) {
                LIZLLL(bool.booleanValue());
            }
        }
    }

    public final void LIZLLL(boolean z) {
        if (C06QY.LIZ.getValue().booleanValue() && !this.e) {
            if (z) {
                if (C1647306Qi.LIZ(this.c).booleanValue()) {
                    DataCenter dataCenter = this.c;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", Boolean.valueOf(z));
                    }
                } else {
                    DataCenter dataCenter2 = this.c;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", Boolean.FALSE);
                    }
                    final View view = this.d;
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        viewGroup.setClipChildren(false);
                        if (viewGroup.getChildCount() > 0 && !LIZJ(viewGroup)) {
                            LIZIZ();
                        }
                        View view2 = this.b.getView();
                        this.b.onViewWillAttach(C1937707bg.LIZ(view));
                        ViewGroup viewGroup2 = (ViewGroup) view;
                        if (LIZJ(viewGroup2)) {
                            this.b.getView().setAlpha(0.0f);
                        }
                        viewGroup2.addView(view2);
                        TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.07ba
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.b.onViewAttached(C1937707bg.LIZ(view));
                            }
                        });
                    }
                    C1673506aA.LJFF().LIZ(ToolbarButton.COMMERCE_LIVE_AD.extended());
                    return;
                }
            } else {
                DataCenter dataCenter3 = this.c;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", Boolean.FALSE);
                }
            }
            LIZIZ();
            C1673506aA.LJFF().LJ(ToolbarButton.COMMERCE_LIVE_AD.extended());
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.c = dataCenter;
        this.d = view;
        this.e = DataCenterExtensionsKt.common(dataCenter).isAnchor();
        this.b.onLoad();
        if (C06QY.LIZ.getValue().booleanValue() && ((dataCenter2 = this.c) == null || !Intrinsics.areEqual(dataCenter2.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE))) {
            DataCenter dataCenter3 = this.c;
            if (dataCenter3 != null) {
                dataCenter3.observe("data_audience_interact_game", this);
            }
            C1673506aA.LIZJ().LIZJ(new C078W(this) { // from class: X.06QA
                public final C078W a;

                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void j0(View view2, DataCenter dataCenter4) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view2, dataCenter4);
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final /* synthetic */ boolean showRedDot() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "parentBehavior");
                    this.a = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C06QA.class.getName());
                        LIZ(this, view2);
                    }
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view2, DataCenter dataCenter4) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
                    IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view2, dataCenter4);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("program_type", "more");
                    linkedHashMap.put("source", "bottom_toolbar");
                    C2359291HGy.LIZLLL().sendLog("livesdk_small_program_audience_icon_show", linkedHashMap, Room.class, C274780Aj3.class);
                    view2.setVisibility(0);
                }

                public static void LIZ(C06QA c06qa, View v) {
                    c06qa.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    c06qa.a.onClick(v);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c06qa.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLiveAdMoreBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLiveAdMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }, ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE);
        }
        LIZLLL(true);
    }
}
