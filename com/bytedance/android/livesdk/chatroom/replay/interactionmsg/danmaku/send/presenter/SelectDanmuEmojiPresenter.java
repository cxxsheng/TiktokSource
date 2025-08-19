package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter;

import X.AbstractC1901107Py;
import X.C07QD;
import X.C07QK;
import X.C07QL;
import X.C07QO;
import X.C07QP;
import X.C1721806hx;
import X.C1726206if;
import X.C1900007Pn;
import X.C1900107Po;
import X.InterfaceC1900307Pq;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SelectDanmuEmojiPresenter;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class SelectDanmuEmojiPresenter extends AbstractC1901107Py implements C07QL, C07QP, InterfaceC1900307Pq {
    public ImageView l;

    @Override // X.C07QL
    public final void LIZ() {
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("emojiDelete", Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1901107Py
    public final List<String> LJIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf("danmuInput");
    }

    @Override // X.C07QL
    public final void dismissDialog() {
        BehaviorSubject<Boolean> behaviorSubject;
        C07QD c07qd = this.j;
        if (c07qd != null && (behaviorSubject = c07qd.LIZ) != null) {
            behaviorSubject.onNext(Boolean.TRUE);
        }
    }

    @Override // X.C07QL
    public final void sendMsg() {
        BehaviorSubject<Boolean> behaviorSubject;
        C07QD c07qd = this.j;
        if (c07qd != null && (behaviorSubject = c07qd.LIZIZ) != null) {
            behaviorSubject.onNext(Boolean.TRUE);
        }
    }

    @Override // X.C07QI
    public final void LJFF() {
        C1900107Po keyBoardObservable;
        super.LJFF();
        VSInputPanelLayout vSInputPanelLayoutOV = LJIILIIL().oV();
        vSInputPanelLayoutOV.getClass();
        vSInputPanelLayoutOV.e.remove(this);
        InputLinearLayout inputLinearLayout = this.g;
        if (inputLinearLayout != null && (keyBoardObservable = inputLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.LIZIZ(this);
        }
    }

    public final void LJIILL() {
        DataCenter dataCenter = this.b;
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("VSCanSendEmojiDanmu"), Boolean.TRUE)) {
            ImageView imageView = this.l;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDanmakuEmoji");
                imageView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 313)));
        }
    }

    @Override // X.AbstractC1901107Py, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1901107Py
    /* renamed from: LJIILJJIL */
    public final void onChanged(KVData kVData) {
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1891227055 && key.equals("danmuInput")) {
                kVData.getData();
            }
        }
    }

    @Override // X.C07QL
    public final void LIZIZ(C07QO c07qo) {
        if (c07qo != null) {
            DataCenter dataCenter = this.b;
            if (c07qo.isLatestUseEmoji()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("vs_emoji_id", String.valueOf(c07qo.getIconId()));
                String description = c07qo.getDescription();
                if (description == null) {
                    description = "";
                }
                linkedHashMap.put("vs_emoji_name", description);
                linkedHashMap.put("vs_emoji_position", String.valueOf(c07qo.getPosition()));
                C1900007Pn.LIZ(linkedHashMap);
                if (dataCenter != null) {
                    C1721806hx.LIZ(dataCenter).LJ("keyboard_recently_emoji_click", linkedHashMap, new Object[0]);
                }
            }
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("emojiSelect", c07qo);
        }
    }

    @Override // X.AbstractC1901107Py
    public final void LJI(C07QK view) {
        boolean zAreEqual;
        C1900107Po keyBoardObservable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.cg2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            zAreEqual = Intrinsics.areEqual(dataCenter.get("VSCanSendEmojiDanmu"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        ImageView imageView = null;
        if (zAreEqual) {
            ImageView imageView2 = this.l;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDanmakuEmoji");
            } else {
                imageView = imageView2;
            }
            UtilityKotlinExtentionsKt.setVisibilityVisible(imageView);
        } else {
            ImageView imageView3 = this.l;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDanmakuEmoji");
            } else {
                imageView = imageView3;
            }
            UtilityKotlinExtentionsKt.setVisibilityGone(imageView);
        }
        VSInputPanelLayout vSInputPanelLayoutOV = LJIILIIL().oV();
        vSInputPanelLayoutOV.getClass();
        vSInputPanelLayoutOV.e.add(this);
        InputLinearLayout inputLinearLayout = this.g;
        if (inputLinearLayout != null && (keyBoardObservable = inputLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.LIZ(this);
        }
    }

    @Override // X.InterfaceC1900307Pq
    public final void updateSoftKeyboardState(boolean z, int i) {
        if (z) {
            TimonTransmit.android_view_View_postDelayed(LJIILIIL().oV(), new Runnable() { // from class: X.07Q3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zAreEqual;
                    int iIntValue;
                    BehaviorSubject<String> behaviorSubject;
                    View viewLIZ;
                    Integer num;
                    Integer num2;
                    int iLJIIJJI = this.a.LJIIJJI();
                    this.a.getClass();
                    if (iLJIIJJI > 10) {
                        DataCenter dataCenter = this.a.b;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("VSDanmuInputKeyboardHeight", Integer.valueOf(iLJIIJJI));
                        }
                        SelectDanmuEmojiPresenter selectDanmuEmojiPresenter = this.a;
                        if (selectDanmuEmojiPresenter.b != null) {
                            VSInputPanelLayout vSInputPanelLayoutOV = selectDanmuEmojiPresenter.LJIILIIL().oV();
                            Context context = selectDanmuEmojiPresenter.LJIILIIL().getContext();
                            DataCenter dataCenter2 = selectDanmuEmojiPresenter.b;
                            Intrinsics.checkNotNull(dataCenter2);
                            DataCenter dataCenter3 = selectDanmuEmojiPresenter.b;
                            int iIntValue2 = 0;
                            if (dataCenter3 != null) {
                                zAreEqual = Intrinsics.areEqual(dataCenter3.get("VSScreenVertical"), Boolean.TRUE);
                            } else {
                                zAreEqual = false;
                            }
                            DataCenter dataCenter4 = selectDanmuEmojiPresenter.b;
                            if (dataCenter4 != null && (num2 = (Integer) dataCenter4.get("VSDanmuInputKeyboardHeight")) != null) {
                                iIntValue2 = num2.intValue();
                            }
                            DataCenter dataCenter5 = selectDanmuEmojiPresenter.b;
                            if (dataCenter5 != null && (num = (Integer) dataCenter5.get("VSDanmuInputEmojiPanelType")) != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            C07QD c07qd = selectDanmuEmojiPresenter.j;
                            if (c07qd != null) {
                                behaviorSubject = c07qd.LJ;
                            } else {
                                behaviorSubject = null;
                            }
                            C07Q7 c07q7 = new C07Q7(context, dataCenter2, new C07Q8(zAreEqual, iIntValue2, iIntValue, behaviorSubject));
                            vSInputPanelLayoutOV.getClass();
                            PanelType panelType = c07q7.LIZLLL;
                            if (vSInputPanelLayoutOV.d.get(panelType) == null && (viewLIZ = c07q7.LIZ(selectDanmuEmojiPresenter)) != null) {
                                vSInputPanelLayoutOV.d.put(panelType, viewLIZ);
                                vSInputPanelLayoutOV.addView(viewLIZ);
                                viewLIZ.setVisibility(8);
                            }
                        }
                    }
                }
            }, 500L);
        }
    }

    @Override // X.C07QP
    public final void LIZJ(PanelType previousPanelType, PanelType currentPanelType) {
        Pair pair;
        Intrinsics.checkNotNullParameter(previousPanelType, "previousPanelType");
        Intrinsics.checkNotNullParameter(currentPanelType, "currentPanelType");
        DataCenter dataCenter = this.b;
        ImageView imageView = null;
        if (dataCenter != null && (pair = (Pair) dataCenter.get("VSDanmuInputDialogEmojiInput")) != null) {
            if (currentPanelType == PanelType.EMOJI) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1900007Pn.LIZ(linkedHashMap);
                DataCenter dataCenter2 = this.b;
                if (dataCenter2 != null) {
                    HashMap mapLIZ = ReplayCommentStatisticLog.LIZ(dataCenter2);
                    mapLIZ.putAll(linkedHashMap);
                    C1721806hx.LIZ(dataCenter2).LIZLLL("input_comment_emoji_panel_show", mapLIZ, new Object[0]);
                }
                ImageView imageView2 = this.l;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivDanmakuEmoji");
                } else {
                    imageView = imageView2;
                }
                imageView.setImageResource(((Number) pair.getSecond()).intValue());
                return;
            }
            ImageView imageView3 = this.l;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDanmakuEmoji");
            } else {
                imageView = imageView3;
            }
            imageView.setImageResource(((Number) pair.getFirst()).intValue());
        }
    }
}
