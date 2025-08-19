package X;

import X.C0XNL;
import X.C2248431Csg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.FeedLiveShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.LiveMatrixInvitationViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.TextRefLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.EnterpriseRoundFrameLayout;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704320uLL {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    public static int LIZ() {
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        return i;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int iLIZ = LIZ();
        int i = iLIZ + 1;
        linkedHashMap.put(C579770Mho.class, new Pair(Integer.valueOf(iLIZ), Integer.valueOf(i)));
        Integer numValueOf = Integer.valueOf(iLIZ);
        AbstractC1704780uM5<C579840Mhv> abstractC1704780uM5 = new AbstractC1704780uM5<C579840Mhv>() { // from class: X.0Mhz
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194f;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C579840Mhv(itemView);
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i);
        AbstractC1704780uM5<C579840Mhv> abstractC1704780uM52 = new AbstractC1704780uM5<C579840Mhv>() { // from class: X.0Mhz
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194f;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C579840Mhv(itemView);
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(iLIZ), "DspMusicData");
        linkedHashMap2.put(Integer.valueOf(i), "DspMusicData");
        int iLIZ2 = LIZ();
        int i2 = iLIZ2 + 1;
        linkedHashMap.put(C1704040uKt.class, new Pair(Integer.valueOf(iLIZ2), Integer.valueOf(i2)));
        Integer numValueOf3 = Integer.valueOf(iLIZ2);
        AbstractC1704780uM5<C1704160uL5> abstractC1704780uM53 = new AbstractC1704780uM5<C1704160uL5>() { // from class: X.0uL6
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1954;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(101);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AbstractC1704730uM0<C1704040uKt>(itemView) { // from class: X.0uL5
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return false;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CONNECTION;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final Bundle p4() {
                        String conversationId;
                        Bundle bundle = new Bundle();
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null) {
                            conversationId = sessionInfo.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        bundle.putString("conversation_id", conversationId);
                        return bundle;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(false).LJIIJ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i2);
        AbstractC1704780uM5<C1704160uL5> abstractC1704780uM54 = new AbstractC1704780uM5<C1704160uL5>() { // from class: X.0uL6
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1954;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(101);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AbstractC1704730uM0<C1704040uKt>(itemView) { // from class: X.0uL5
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return false;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CONNECTION;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final Bundle p4() {
                        String conversationId;
                        Bundle bundle = new Bundle();
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null) {
                            conversationId = sessionInfo.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        bundle.putString("conversation_id", conversationId);
                        return bundle;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(false).LJIIJ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(iLIZ2), "EnterpriseConnectionData");
        linkedHashMap2.put(Integer.valueOf(i2), "EnterpriseConnectionData");
        int iLIZ3 = LIZ();
        int i3 = iLIZ3 + 1;
        linkedHashMap.put(C1704670uLu.class, new Pair(Integer.valueOf(iLIZ3), Integer.valueOf(i3)));
        Integer numValueOf5 = Integer.valueOf(iLIZ3);
        C1704580uLl c1704580uLl = new C1704580uLl();
        c1704580uLl.LIZ = true;
        linkedHashMap3.put(numValueOf5, c1704580uLl);
        Integer numValueOf6 = Integer.valueOf(i3);
        C1704580uLl c1704580uLl2 = new C1704580uLl();
        c1704580uLl2.LIZ = false;
        linkedHashMap3.put(numValueOf6, c1704580uLl2);
        linkedHashMap2.put(Integer.valueOf(iLIZ3), "EnterpriseContentEvaluationData");
        linkedHashMap2.put(Integer.valueOf(i3), "EnterpriseContentEvaluationData");
        int iLIZ4 = LIZ();
        int i4 = iLIZ4 + 1;
        linkedHashMap.put(C1704680uLv.class, new Pair(Integer.valueOf(iLIZ4), Integer.valueOf(i4)));
        Integer numValueOf7 = Integer.valueOf(iLIZ4);
        C1704590uLm c1704590uLm = new C1704590uLm();
        c1704590uLm.LIZ = true;
        linkedHashMap3.put(numValueOf7, c1704590uLm);
        Integer numValueOf8 = Integer.valueOf(i4);
        C1704590uLm c1704590uLm2 = new C1704590uLm();
        c1704590uLm2.LIZ = false;
        linkedHashMap3.put(numValueOf8, c1704590uLm2);
        linkedHashMap2.put(Integer.valueOf(iLIZ4), "EnterpriseCustomInformationInputData");
        linkedHashMap2.put(Integer.valueOf(i4), "EnterpriseCustomInformationInputData");
        int iLIZ5 = LIZ();
        int i5 = iLIZ5 + 1;
        linkedHashMap.put(C1704690uLw.class, new Pair(Integer.valueOf(iLIZ5), Integer.valueOf(i5)));
        Integer numValueOf9 = Integer.valueOf(iLIZ5);
        C1704600uLn c1704600uLn = new C1704600uLn();
        c1704600uLn.LIZ = true;
        linkedHashMap3.put(numValueOf9, c1704600uLn);
        Integer numValueOf10 = Integer.valueOf(i5);
        C1704600uLn c1704600uLn2 = new C1704600uLn();
        c1704600uLn2.LIZ = false;
        linkedHashMap3.put(numValueOf10, c1704600uLn2);
        linkedHashMap2.put(Integer.valueOf(iLIZ5), "EnterprisePhoneVerificationData");
        linkedHashMap2.put(Integer.valueOf(i5), "EnterprisePhoneVerificationData");
        int iLIZ6 = LIZ();
        int i6 = iLIZ6 + 1;
        linkedHashMap.put(C1704700uLx.class, new Pair(Integer.valueOf(iLIZ6), Integer.valueOf(i6)));
        Integer numValueOf11 = Integer.valueOf(iLIZ6);
        AbstractC1704790uM6<C1704430uLW> abstractC1704790uM6 = new AbstractC1704790uM6<C1704430uLW>() { // from class: X.0uLV
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewLIZLLL = LIZLLL(R.layout.__res_0x7f0d1953, parent);
                return new AbstractC1704500uLd<C1704700uLx>(viewLIZLLL) { // from class: X.0uLW
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.SERVICE_RATING;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewLIZLLL);
                        Intrinsics.checkNotNullParameter(viewLIZLLL, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIi
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }
                };
            }
        };
        abstractC1704790uM6.LIZ = true;
        linkedHashMap3.put(numValueOf11, abstractC1704790uM6);
        Integer numValueOf12 = Integer.valueOf(i6);
        AbstractC1704790uM6<C1704430uLW> abstractC1704790uM62 = new AbstractC1704790uM6<C1704430uLW>() { // from class: X.0uLV
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewLIZLLL = LIZLLL(R.layout.__res_0x7f0d1953, parent);
                return new AbstractC1704500uLd<C1704700uLx>(viewLIZLLL) { // from class: X.0uLW
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.SERVICE_RATING;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewLIZLLL);
                        Intrinsics.checkNotNullParameter(viewLIZLLL, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIi
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }
                };
            }
        };
        abstractC1704790uM62.LIZ = false;
        linkedHashMap3.put(numValueOf12, abstractC1704790uM62);
        linkedHashMap2.put(Integer.valueOf(iLIZ6), "EnterpriseServiceRatingData");
        linkedHashMap2.put(Integer.valueOf(i6), "EnterpriseServiceRatingData");
        int iLIZ7 = LIZ();
        int i7 = iLIZ7 + 1;
        linkedHashMap.put(C1704130uL2.class, new Pair(Integer.valueOf(iLIZ7), Integer.valueOf(i7)));
        Integer numValueOf13 = Integer.valueOf(iLIZ7);
        AbstractC1704790uM6<C1704150uL4> abstractC1704790uM63 = new AbstractC1704790uM6<C1704150uL4>() { // from class: X.0uLR
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C1704150uL4(LIZLLL(R.layout.__res_0x7f0d1953, parent));
            }
        };
        abstractC1704790uM63.LIZ = true;
        linkedHashMap3.put(numValueOf13, abstractC1704790uM63);
        Integer numValueOf14 = Integer.valueOf(i7);
        AbstractC1704790uM6<C1704150uL4> abstractC1704790uM64 = new AbstractC1704790uM6<C1704150uL4>() { // from class: X.0uLR
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C1704150uL4(LIZLLL(R.layout.__res_0x7f0d1953, parent));
            }
        };
        abstractC1704790uM64.LIZ = false;
        linkedHashMap3.put(numValueOf14, abstractC1704790uM64);
        linkedHashMap2.put(Integer.valueOf(iLIZ7), "EnterpriseImageCardData");
        linkedHashMap2.put(Integer.valueOf(i7), "EnterpriseImageCardData");
        int iLIZ8 = LIZ();
        int i8 = iLIZ8 + 1;
        linkedHashMap.put(C1704310uLK.class, new Pair(Integer.valueOf(iLIZ8), Integer.valueOf(i8)));
        Integer numValueOf15 = Integer.valueOf(iLIZ8);
        AbstractC1704780uM5<C1704740uM1> abstractC1704780uM55 = new AbstractC1704780uM5<C1704740uM1>() { // from class: X.0uM2
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(66);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d18f8);
                }
                return ((Number) callScope.getCallResult().value).intValue();
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AbstractC1704730uM0<C1704310uLK>(itemView) { // from class: X.0uM1
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CUSTOMIZED_CARD_WITH_FIXED_HEIGHT;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final Bundle p4() {
                        String string;
                        String str;
                        IMUser singleChatFromUser;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("is_single_session_info", this.n4 instanceof SingleSessionInfo);
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            string = Integer.valueOf(singleChatFromUser.getFollowStatus()).toString();
                        } else {
                            string = null;
                        }
                        bundle.putString("follow_status", string);
                        SessionInfo sessionInfo2 = this.n4;
                        if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                            str = "2";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        bundle.putString("conversation_type", str);
                        SessionInfo sessionInfo3 = this.n4;
                        if (sessionInfo3 instanceof SingleSessionInfo) {
                            Intrinsics.checkNotNull(sessionInfo3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
                            bundle.putSerializable("im_ad_log", ((SingleSessionInfo) sessionInfo3).getImAdLog());
                        }
                        return bundle;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.AbstractC1704730uM0, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /* renamed from: s4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final void r2(C1704310uLK item, int i9, List<Object> payloads) {
                        EnterpriseRoundFrameLayout enterpriseRoundFrameLayout;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i9, payloads);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hr2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EnterpriseRoundFrameLayout) {
                            enterpriseRoundFrameLayout = (EnterpriseRoundFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        } else {
                            enterpriseRoundFrameLayout = null;
                        }
                        if (this.g2) {
                            if (enterpriseRoundFrameLayout != null) {
                                enterpriseRoundFrameLayout.setInterceptTouch(true);
                                enterpriseRoundFrameLayout.setEnableLongClickCheck(false);
                                return;
                            }
                            return;
                        }
                        if (enterpriseRoundFrameLayout == null) {
                            return;
                        }
                        enterpriseRoundFrameLayout.setInterceptTouch(false);
                        enterpriseRoundFrameLayout.setEnableLongClickCheck(true);
                    }
                };
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf15, abstractC1704780uM55);
        Integer numValueOf16 = Integer.valueOf(i8);
        AbstractC1704780uM5<C1704740uM1> abstractC1704780uM56 = new AbstractC1704780uM5<C1704740uM1>() { // from class: X.0uM2
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(66);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d18f8);
                }
                return ((Number) callScope.getCallResult().value).intValue();
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AbstractC1704730uM0<C1704310uLK>(itemView) { // from class: X.0uM1
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CUSTOMIZED_CARD_WITH_FIXED_HEIGHT;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final Bundle p4() {
                        String string;
                        String str;
                        IMUser singleChatFromUser;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("is_single_session_info", this.n4 instanceof SingleSessionInfo);
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            string = Integer.valueOf(singleChatFromUser.getFollowStatus()).toString();
                        } else {
                            string = null;
                        }
                        bundle.putString("follow_status", string);
                        SessionInfo sessionInfo2 = this.n4;
                        if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                            str = "2";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        bundle.putString("conversation_type", str);
                        SessionInfo sessionInfo3 = this.n4;
                        if (sessionInfo3 instanceof SingleSessionInfo) {
                            Intrinsics.checkNotNull(sessionInfo3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
                            bundle.putSerializable("im_ad_log", ((SingleSessionInfo) sessionInfo3).getImAdLog());
                        }
                        return bundle;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.AbstractC1704730uM0, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /* renamed from: s4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final void r2(C1704310uLK item, int i9, List<Object> payloads) {
                        EnterpriseRoundFrameLayout enterpriseRoundFrameLayout;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i9, payloads);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hr2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EnterpriseRoundFrameLayout) {
                            enterpriseRoundFrameLayout = (EnterpriseRoundFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        } else {
                            enterpriseRoundFrameLayout = null;
                        }
                        if (this.g2) {
                            if (enterpriseRoundFrameLayout != null) {
                                enterpriseRoundFrameLayout.setInterceptTouch(true);
                                enterpriseRoundFrameLayout.setEnableLongClickCheck(false);
                                return;
                            }
                            return;
                        }
                        if (enterpriseRoundFrameLayout == null) {
                            return;
                        }
                        enterpriseRoundFrameLayout.setInterceptTouch(false);
                        enterpriseRoundFrameLayout.setEnableLongClickCheck(true);
                    }
                };
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf16, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(iLIZ8), "EnterpriseCardFixedHeightData");
        linkedHashMap2.put(Integer.valueOf(i8), "EnterpriseCardFixedHeightData");
        int iLIZ9 = LIZ();
        int i9 = iLIZ9 + 1;
        linkedHashMap.put(C1704050uKu.class, new Pair(Integer.valueOf(iLIZ9), Integer.valueOf(i9)));
        Integer numValueOf17 = Integer.valueOf(iLIZ9);
        AbstractC1704790uM6<C1704180uL7> abstractC1704790uM65 = new AbstractC1704790uM6<C1704180uL7>() { // from class: X.0uLS
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704050uKu>(LIZLLL(R.layout.__res_0x7f0d1953, parent)) { // from class: X.0uL7
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CUSTOMIZED_CARD;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704790uM65.LIZ = true;
        linkedHashMap3.put(numValueOf17, abstractC1704790uM65);
        Integer numValueOf18 = Integer.valueOf(i9);
        AbstractC1704790uM6<C1704180uL7> abstractC1704790uM66 = new AbstractC1704790uM6<C1704180uL7>() { // from class: X.0uLS
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704050uKu>(LIZLLL(R.layout.__res_0x7f0d1953, parent)) { // from class: X.0uL7
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.CUSTOMIZED_CARD;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704790uM66.LIZ = false;
        linkedHashMap3.put(numValueOf18, abstractC1704790uM66);
        linkedHashMap2.put(Integer.valueOf(iLIZ9), "EnterpriseCardData");
        linkedHashMap2.put(Integer.valueOf(i9), "EnterpriseCardData");
        int iLIZ10 = LIZ();
        int i10 = iLIZ10 + 1;
        linkedHashMap.put(C1704260uLF.class, new Pair(Integer.valueOf(iLIZ10), Integer.valueOf(i10)));
        Integer numValueOf19 = Integer.valueOf(iLIZ10);
        AbstractC1704790uM6<C1704250uLE> abstractC1704790uM67 = new AbstractC1704790uM6<C1704250uLE>() { // from class: X.0uLT
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704260uLF>(LIZLLL(R.layout.__res_0x7f0d1953, parent)) { // from class: X.0uLE
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.PRODUCT_LIST_CARD;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            if (textView != null) {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            Map<String, String> localExt = msg.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                            localExt.put("title_color", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI)));
                            Map<String, String> localExt2 = msg.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                            localExt2.put("recommend_color", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILIIL)));
                        }
                    }
                };
            }
        };
        abstractC1704790uM67.LIZ = true;
        linkedHashMap3.put(numValueOf19, abstractC1704790uM67);
        Integer numValueOf20 = Integer.valueOf(i10);
        AbstractC1704790uM6<C1704250uLE> abstractC1704790uM68 = new AbstractC1704790uM6<C1704250uLE>() { // from class: X.0uLT
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704260uLF>(LIZLLL(R.layout.__res_0x7f0d1953, parent)) { // from class: X.0uLE
                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.PRODUCT_LIST_CARD;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            if (textView != null) {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            Map<String, String> localExt = msg.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                            localExt.put("title_color", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI)));
                            Map<String, String> localExt2 = msg.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                            localExt2.put("recommend_color", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILIIL)));
                        }
                    }
                };
            }
        };
        abstractC1704790uM68.LIZ = false;
        linkedHashMap3.put(numValueOf20, abstractC1704790uM68);
        linkedHashMap2.put(Integer.valueOf(iLIZ10), "EnterpriseProductListData");
        linkedHashMap2.put(Integer.valueOf(i10), "EnterpriseProductListData");
        int iLIZ11 = LIZ();
        int i11 = iLIZ11 + 1;
        linkedHashMap.put(C1704220uLB.class, new Pair(Integer.valueOf(iLIZ11), Integer.valueOf(i11)));
        Integer numValueOf21 = Integer.valueOf(iLIZ11);
        AbstractC1704790uM6<C1704190uL8> abstractC1704790uM69 = new AbstractC1704790uM6<C1704190uL8>() { // from class: X.0uLU
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704220uLB>(LIZLLL(R.layout.__res_0x7f0d1954, parent)) { // from class: X.0uL8
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int S2() {
                        return 4;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.ENTER_CHAT_FROM_VIDEO_COMMENT_LINK;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final void r4() {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
                        if (imageView != null) {
                            imageView.setVisibility(4);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(false).LJIIJ);
                        }
                    }
                };
            }
        };
        abstractC1704790uM69.LIZ = true;
        linkedHashMap3.put(numValueOf21, abstractC1704790uM69);
        Integer numValueOf22 = Integer.valueOf(i11);
        AbstractC1704790uM6<C1704190uL8> abstractC1704790uM610 = new AbstractC1704790uM6<C1704190uL8>() { // from class: X.0uLU
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AbstractC1704730uM0<C1704220uLB>(LIZLLL(R.layout.__res_0x7f0d1954, parent)) { // from class: X.0uL8
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int S2() {
                        return 4;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final EnterpriseMessageCardType q4() {
                        return EnterpriseMessageCardType.ENTER_CHAT_FROM_VIDEO_COMMENT_LINK;
                    }

                    @Override // X.AbstractC1704730uM0
                    public final void r4() {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
                        if (imageView != null) {
                            imageView.setVisibility(4);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(false).LJIIJ);
                        }
                    }
                };
            }
        };
        abstractC1704790uM610.LIZ = false;
        linkedHashMap3.put(numValueOf22, abstractC1704790uM610);
        linkedHashMap2.put(Integer.valueOf(iLIZ11), "EnterChatFromVideoCommentLinkData");
        linkedHashMap2.put(Integer.valueOf(i11), "EnterChatFromVideoCommentLinkData");
        int iLIZ12 = LIZ();
        int i12 = iLIZ12 + 1;
        linkedHashMap.put(C1703780uKT.class, new Pair(Integer.valueOf(iLIZ12), Integer.valueOf(i12)));
        Integer numValueOf23 = Integer.valueOf(iLIZ12);
        AbstractC1704780uM5<FeedLiveShareInviteViewHolder> abstractC1704780uM57 = new AbstractC1704780uM5<FeedLiveShareInviteViewHolder>() { // from class: X.0uLO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1958;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1013);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FeedLiveShareInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf23, abstractC1704780uM57);
        Integer numValueOf24 = Integer.valueOf(i12);
        AbstractC1704780uM5<FeedLiveShareInviteViewHolder> abstractC1704780uM58 = new AbstractC1704780uM5<FeedLiveShareInviteViewHolder>() { // from class: X.0uLO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1958;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1013);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FeedLiveShareInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf24, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(iLIZ12), "FeedLiveShareInviteData");
        linkedHashMap2.put(Integer.valueOf(i12), "FeedLiveShareInviteData");
        int iLIZ13 = LIZ();
        int i13 = iLIZ13 + 1;
        linkedHashMap.put(C1703820uKX.class, new Pair(Integer.valueOf(iLIZ13), Integer.valueOf(i13)));
        Integer numValueOf25 = Integer.valueOf(iLIZ13);
        AbstractC1704780uM5<C2248421Csf> abstractC1704780uM59 = new AbstractC1704780uM5<C2248421Csf>() { // from class: X.0uLM
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(97);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248421Csf(itemView);
            }
        };
        abstractC1704780uM59.LIZ = true;
        linkedHashMap3.put(numValueOf25, abstractC1704780uM59);
        Integer numValueOf26 = Integer.valueOf(i13);
        AbstractC1704780uM5<C2248421Csf> abstractC1704780uM510 = new AbstractC1704780uM5<C2248421Csf>() { // from class: X.0uLM
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(97);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2248421Csf(itemView);
            }
        };
        abstractC1704780uM510.LIZ = false;
        linkedHashMap3.put(numValueOf26, abstractC1704780uM510);
        linkedHashMap2.put(Integer.valueOf(iLIZ13), "GameShareInviteData");
        linkedHashMap2.put(Integer.valueOf(i13), "GameShareInviteData");
        int iLIZ14 = LIZ();
        int i14 = iLIZ14 + 1;
        linkedHashMap.put(C1733210v5w.class, new Pair(Integer.valueOf(iLIZ14), Integer.valueOf(i14)));
        Integer numValueOf27 = Integer.valueOf(iLIZ14);
        AbstractC1704780uM5<C2248431Csg> abstractC1704780uM511 = new AbstractC1704780uM5<C2248431Csg>() { // from class: X.0uLN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1971;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(97);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C1733210v5w>(itemView) { // from class: X.1Csg
                    public RemoteImageView U4;
                    public DmtTextView V4;
                    public DmtTextView W4;
                    public DmtTextView X4;
                    public DmtTextView Y4;
                    public DmtTextView Z4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        this.V4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.W4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3i5_res_0x7f0abfc7);
                        this.X4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_user_name);
                        this.Y4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3i1_res_0x7f0abfc3);
                        this.Z4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xh6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        IMGameShareInviteContent iMGameShareInviteContent;
                        String str;
                        String str2;
                        Object objLJIILL;
                        String strLJIIZILJ;
                        String strLJIILLIIL;
                        String conversationId;
                        String strLJIL;
                        String strLJIJJ;
                        String strLJIJJLI;
                        String strLJIJ;
                        super.onAttachedToWindow();
                        if (!this.u2) {
                            BaseContent baseContent = this.C1;
                            if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
                                boolean zIsInstalledApp = ToolUtils.isInstalledApp(this.itemView.getContext(), iMGameShareInviteContent.getPackageName());
                                if (iMGameShareInviteContent.getSchemeDomain() == IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() && !zIsInstalledApp) {
                                    str = "download";
                                } else {
                                    str = "available";
                                }
                                if (C20456814uR.LIZIZ(Z2())) {
                                    str2 = "group";
                                } else {
                                    str2 = "private";
                                }
                                C1733210v5w c1733210v5w = (C1733210v5w) this.v2;
                                String str3 = "";
                                if (c1733210v5w == null || (objLJIILL = c1733210v5w.LJIILL()) == null) {
                                    objLJIILL = "";
                                }
                                C1733210v5w c1733210v5w2 = (C1733210v5w) this.v2;
                                if (c1733210v5w2 == null || (strLJIIZILJ = c1733210v5w2.LJIIZILJ()) == null) {
                                    strLJIIZILJ = "";
                                }
                                C1733210v5w c1733210v5w3 = (C1733210v5w) this.v2;
                                if (c1733210v5w3 == null || (strLJIILLIIL = c1733210v5w3.LJIILLIIL()) == null) {
                                    strLJIILLIIL = "";
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("status", str);
                                eventMapBuilderNewBuilder.appendParam("chat_type", str2);
                                eventMapBuilderNewBuilder.appendParam("game_app_id", objLJIILL);
                                eventMapBuilderNewBuilder.appendParam("link_id", strLJIIZILJ);
                                if (!Intrinsics.areEqual(str2, "group")) {
                                    conversationId = "";
                                } else {
                                    conversationId = Z2().getConversationId();
                                }
                                eventMapBuilderNewBuilder.appendParam("to_group_id", conversationId);
                                eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
                                eventMapBuilderNewBuilder.appendParam("invite_type", strLJIILLIIL);
                                C1733210v5w c1733210v5w4 = (C1733210v5w) this.v2;
                                if (c1733210v5w4 == null || (strLJIL = c1733210v5w4.LJIL()) == null) {
                                    strLJIL = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("game_sign", strLJIL);
                                StringBuilder sb = new StringBuilder();
                                C1733210v5w c1733210v5w5 = (C1733210v5w) this.v2;
                                if (c1733210v5w5 == null || (strLJIJJ = c1733210v5w5.LJIJJ()) == null) {
                                    strLJIJJ = "";
                                }
                                sb.append(strLJIJJ);
                                sb.append('_');
                                C1733210v5w c1733210v5w6 = (C1733210v5w) this.v2;
                                if (c1733210v5w6 == null || (strLJIJJLI = c1733210v5w6.LJIJJLI()) == null) {
                                    strLJIJJLI = "";
                                }
                                sb.append(strLJIJJLI);
                                eventMapBuilderNewBuilder.appendParam("player_info", sb.toString());
                                C1733210v5w c1733210v5w7 = (C1733210v5w) this.v2;
                                if (c1733210v5w7 != null && (strLJIJ = c1733210v5w7.LJIJ()) != null) {
                                    str3 = strLJIJ;
                                }
                                eventMapBuilderNewBuilder.appendParam("room_type", str3);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH", "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH", "logGameInviteCardShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIf
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i15, List payloads) {
                        String strLJIL;
                        String strLJIJJ;
                        String strLJIJJLI;
                        IMGameShareInviteContent iMGameShareInviteContent;
                        String packageName;
                        String strLIZLLL;
                        String strLJIJI;
                        IMGameShareInviteContent iMGameShareInviteContent2;
                        Map<String, String> extra;
                        IMGameShareInviteContent iMGameShareInviteContent3;
                        String strLJIILJJIL;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i15, payloads);
                        C1733210v5w c1733210v5w = (C1733210v5w) this.v2;
                        String coverUrl = null;
                        if (c1733210v5w != null) {
                            strLJIL = c1733210v5w.LJIL();
                        } else {
                            strLJIL = null;
                        }
                        C1733210v5w c1733210v5w2 = (C1733210v5w) this.v2;
                        if (c1733210v5w2 != null) {
                            strLJIJJ = c1733210v5w2.LJIJJ();
                        } else {
                            strLJIJJ = null;
                        }
                        C1733210v5w c1733210v5w3 = (C1733210v5w) this.v2;
                        if (c1733210v5w3 != null) {
                            strLJIJJLI = c1733210v5w3.LJIJJLI();
                        } else {
                            strLJIJJLI = null;
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(strLJIL)) {
                            DmtTextView dmtTextView = this.W4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(strLJIL);
                            }
                            DmtTextView dmtTextView2 = this.W4;
                            if (dmtTextView2 != null) {
                                C1707880uR5.LJFF(dmtTextView2);
                            }
                            DmtTextView dmtTextView3 = this.X4;
                            if (dmtTextView3 != null) {
                                C1707880uR5.LIZLLL(dmtTextView3);
                            }
                            DmtTextView dmtTextView4 = this.Y4;
                            if (dmtTextView4 != null) {
                                C1707880uR5.LIZLLL(dmtTextView4);
                            }
                        } else if (IMExtensionsKt.isNonNullOrEmpty(strLJIJJ) && IMExtensionsKt.isNonNullOrEmpty(strLJIJJLI)) {
                            DmtTextView dmtTextView5 = this.W4;
                            if (dmtTextView5 != null) {
                                C1707880uR5.LIZLLL(dmtTextView5);
                            }
                            DmtTextView dmtTextView6 = this.X4;
                            if (dmtTextView6 != null) {
                                C1707880uR5.LJFF(dmtTextView6);
                            }
                            DmtTextView dmtTextView7 = this.Y4;
                            if (dmtTextView7 != null) {
                                C1707880uR5.LJFF(dmtTextView7);
                            }
                            DmtTextView dmtTextView8 = this.X4;
                            if (dmtTextView8 != null) {
                                dmtTextView8.setText(strLJIJJ);
                            }
                            DmtTextView dmtTextView9 = this.Y4;
                            if (dmtTextView9 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('-');
                                sb.append(strLJIJJLI);
                                dmtTextView9.setText(StringBuilderCache.release(sb));
                            }
                        } else {
                            DmtTextView dmtTextView10 = this.W4;
                            if (dmtTextView10 != null) {
                                C1707880uR5.LIZLLL(dmtTextView10);
                            }
                            DmtTextView dmtTextView11 = this.X4;
                            if (dmtTextView11 != null) {
                                C1707880uR5.LIZLLL(dmtTextView11);
                            }
                            DmtTextView dmtTextView12 = this.Y4;
                            if (dmtTextView12 != null) {
                                C1707880uR5.LIZLLL(dmtTextView12);
                            }
                        }
                        T t2 = this.v2;
                        if (t2 != 0) {
                            IMGameShareInviteContent iMGameShareInviteContent4 = (IMGameShareInviteContent) t2.LIZIZ;
                            if (iMGameShareInviteContent4 != null) {
                                packageName = iMGameShareInviteContent4.getPackageName();
                            } else {
                                packageName = null;
                            }
                            if (IMExtensionsKt.isNonNullOrEmpty(packageName) && (iMGameShareInviteContent3 = (IMGameShareInviteContent) t2.LIZIZ) != null && iMGameShareInviteContent3.getShouldCheckAppExists() && !ToolUtils.isInstalledApp(this.itemView.getContext(), packageName)) {
                                DmtTextView dmtTextView13 = this.Z4;
                                if (dmtTextView13 != null) {
                                    dmtTextView13.setText(this.itemView.getContext().getString(R.string.__res_0x7f114026));
                                }
                                DmtTextView dmtTextView14 = this.V4;
                                if (dmtTextView14 != null) {
                                    C1733210v5w c1733210v5w4 = (C1733210v5w) this.v2;
                                    if (c1733210v5w4 != null) {
                                        strLJIILJJIL = c1733210v5w4.LJIILJJIL();
                                    } else {
                                        strLJIILJJIL = null;
                                    }
                                    dmtTextView14.setText(strLJIILJJIL);
                                }
                            } else {
                                T t3 = this.v2;
                                if (t3 != 0 && (iMGameShareInviteContent2 = (IMGameShareInviteContent) t3.LIZIZ) != null && (extra = iMGameShareInviteContent2.getExtra()) != null) {
                                    strLIZLLL = extra.get("room_info");
                                } else {
                                    strLIZLLL = null;
                                }
                                DmtTextView dmtTextView15 = this.Z4;
                                if (dmtTextView15 != null) {
                                    if ((strLIZLLL == null || strLIZLLL.length() == 0) && (strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL()) == null) {
                                        strLIZLLL = "";
                                    }
                                    dmtTextView15.setText(strLIZLLL);
                                }
                                DmtTextView dmtTextView16 = this.V4;
                                if (dmtTextView16 != null) {
                                    C1733210v5w c1733210v5w5 = (C1733210v5w) this.v2;
                                    if (c1733210v5w5 != null) {
                                        strLJIJI = c1733210v5w5.LJIJI();
                                    } else {
                                        strLJIJI = null;
                                    }
                                    dmtTextView16.setText(strLJIJI);
                                }
                            }
                        }
                        T t4 = this.v2;
                        if (t4 != 0 && (iMGameShareInviteContent = (IMGameShareInviteContent) t4.LIZIZ) != null) {
                            coverUrl = iMGameShareInviteContent.getCoverUrl();
                        }
                        if (!TextUtils.isEmpty(coverUrl)) {
                            C555440Ljf c555440Ljf = new C555440Ljf(this.U4);
                            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                            frescoLoadParams.LIZLLL = coverUrl;
                            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                            c555440Ljf.LIZ("cause_MLBBGameShareInviteVH");
                            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_game_invite);
                            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                            frescoLoadParams2.LJJIIZ = drawable;
                            ImFrescoHelper.loadFresco(frescoLoadParams2);
                        } else {
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.U4);
                            c555440Ljf2.LIZ.LJ = R.drawable.im_msg_game_default;
                            c555440Ljf2.LIZ("cause_MLBBGameShareInviteVH2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH$bindClickHandle$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, MLBBGameShareInviteVH$bindClickHandle$1.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(MLBBGameShareInviteVH$bindClickHandle$1 mLBBGameShareInviteVH$bindClickHandle$1, View view) {
                                    IMGameShareInviteContent iMGameShareInviteContent5;
                                    C2248431Csg c2248431Csg = mLBBGameShareInviteVH$bindClickHandle$1.a;
                                    BaseContent baseContent = c2248431Csg.C1;
                                    String simpleName = null;
                                    if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent5 = (IMGameShareInviteContent) baseContent) != null) {
                                        List<String> list = OpenPlatformSchemaUtils.LIZ;
                                        Context context = c2248431Csg.itemView.getContext();
                                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                        OpenPlatformSchemaUtils.LIZ((Activity) context, iMGameShareInviteContent5).doOnNext(new AConsumerS121S0100000_34(new ALambdaS520S0200000_48(c2248431Csg, iMGameShareInviteContent5, 54), 93)).onErrorResumeNext(Observable.empty()).subscribe();
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(mLBBGameShareInviteVH$bindClickHandle$1.toString());
                                            sb2.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.gam34.mlbb.MLBBGameShareInviteVH$bindClickHandle$1", "com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_mlbb_MLBBGameShareInviteVH$bindClickHandle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                };
            }
        };
        abstractC1704780uM511.LIZ = true;
        linkedHashMap3.put(numValueOf27, abstractC1704780uM511);
        Integer numValueOf28 = Integer.valueOf(i14);
        AbstractC1704780uM5<C2248431Csg> abstractC1704780uM512 = new AbstractC1704780uM5<C2248431Csg>() { // from class: X.0uLN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1971;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(97);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C1733210v5w>(itemView) { // from class: X.1Csg
                    public RemoteImageView U4;
                    public DmtTextView V4;
                    public DmtTextView W4;
                    public DmtTextView X4;
                    public DmtTextView Y4;
                    public DmtTextView Z4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        this.V4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.W4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3i5_res_0x7f0abfc7);
                        this.X4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_user_name);
                        this.Y4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3i1_res_0x7f0abfc3);
                        this.Z4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xh6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        IMGameShareInviteContent iMGameShareInviteContent;
                        String str;
                        String str2;
                        Object objLJIILL;
                        String strLJIIZILJ;
                        String strLJIILLIIL;
                        String conversationId;
                        String strLJIL;
                        String strLJIJJ;
                        String strLJIJJLI;
                        String strLJIJ;
                        super.onAttachedToWindow();
                        if (!this.u2) {
                            BaseContent baseContent = this.C1;
                            if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
                                boolean zIsInstalledApp = ToolUtils.isInstalledApp(this.itemView.getContext(), iMGameShareInviteContent.getPackageName());
                                if (iMGameShareInviteContent.getSchemeDomain() == IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() && !zIsInstalledApp) {
                                    str = "download";
                                } else {
                                    str = "available";
                                }
                                if (C20456814uR.LIZIZ(Z2())) {
                                    str2 = "group";
                                } else {
                                    str2 = "private";
                                }
                                C1733210v5w c1733210v5w = (C1733210v5w) this.v2;
                                String str3 = "";
                                if (c1733210v5w == null || (objLJIILL = c1733210v5w.LJIILL()) == null) {
                                    objLJIILL = "";
                                }
                                C1733210v5w c1733210v5w2 = (C1733210v5w) this.v2;
                                if (c1733210v5w2 == null || (strLJIIZILJ = c1733210v5w2.LJIIZILJ()) == null) {
                                    strLJIIZILJ = "";
                                }
                                C1733210v5w c1733210v5w3 = (C1733210v5w) this.v2;
                                if (c1733210v5w3 == null || (strLJIILLIIL = c1733210v5w3.LJIILLIIL()) == null) {
                                    strLJIILLIIL = "";
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("status", str);
                                eventMapBuilderNewBuilder.appendParam("chat_type", str2);
                                eventMapBuilderNewBuilder.appendParam("game_app_id", objLJIILL);
                                eventMapBuilderNewBuilder.appendParam("link_id", strLJIIZILJ);
                                if (!Intrinsics.areEqual(str2, "group")) {
                                    conversationId = "";
                                } else {
                                    conversationId = Z2().getConversationId();
                                }
                                eventMapBuilderNewBuilder.appendParam("to_group_id", conversationId);
                                eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
                                eventMapBuilderNewBuilder.appendParam("invite_type", strLJIILLIIL);
                                C1733210v5w c1733210v5w4 = (C1733210v5w) this.v2;
                                if (c1733210v5w4 == null || (strLJIL = c1733210v5w4.LJIL()) == null) {
                                    strLJIL = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("game_sign", strLJIL);
                                StringBuilder sb = new StringBuilder();
                                C1733210v5w c1733210v5w5 = (C1733210v5w) this.v2;
                                if (c1733210v5w5 == null || (strLJIJJ = c1733210v5w5.LJIJJ()) == null) {
                                    strLJIJJ = "";
                                }
                                sb.append(strLJIJJ);
                                sb.append('_');
                                C1733210v5w c1733210v5w6 = (C1733210v5w) this.v2;
                                if (c1733210v5w6 == null || (strLJIJJLI = c1733210v5w6.LJIJJLI()) == null) {
                                    strLJIJJLI = "";
                                }
                                sb.append(strLJIJJLI);
                                eventMapBuilderNewBuilder.appendParam("player_info", sb.toString());
                                C1733210v5w c1733210v5w7 = (C1733210v5w) this.v2;
                                if (c1733210v5w7 != null && (strLJIJ = c1733210v5w7.LJIJ()) != null) {
                                    str3 = strLJIJ;
                                }
                                eventMapBuilderNewBuilder.appendParam("room_type", str3);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH", "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH", "logGameInviteCardShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIf
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i15, List payloads) {
                        String strLJIL;
                        String strLJIJJ;
                        String strLJIJJLI;
                        IMGameShareInviteContent iMGameShareInviteContent;
                        String packageName;
                        String strLIZLLL;
                        String strLJIJI;
                        IMGameShareInviteContent iMGameShareInviteContent2;
                        Map<String, String> extra;
                        IMGameShareInviteContent iMGameShareInviteContent3;
                        String strLJIILJJIL;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i15, payloads);
                        C1733210v5w c1733210v5w = (C1733210v5w) this.v2;
                        String coverUrl = null;
                        if (c1733210v5w != null) {
                            strLJIL = c1733210v5w.LJIL();
                        } else {
                            strLJIL = null;
                        }
                        C1733210v5w c1733210v5w2 = (C1733210v5w) this.v2;
                        if (c1733210v5w2 != null) {
                            strLJIJJ = c1733210v5w2.LJIJJ();
                        } else {
                            strLJIJJ = null;
                        }
                        C1733210v5w c1733210v5w3 = (C1733210v5w) this.v2;
                        if (c1733210v5w3 != null) {
                            strLJIJJLI = c1733210v5w3.LJIJJLI();
                        } else {
                            strLJIJJLI = null;
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(strLJIL)) {
                            DmtTextView dmtTextView = this.W4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(strLJIL);
                            }
                            DmtTextView dmtTextView2 = this.W4;
                            if (dmtTextView2 != null) {
                                C1707880uR5.LJFF(dmtTextView2);
                            }
                            DmtTextView dmtTextView3 = this.X4;
                            if (dmtTextView3 != null) {
                                C1707880uR5.LIZLLL(dmtTextView3);
                            }
                            DmtTextView dmtTextView4 = this.Y4;
                            if (dmtTextView4 != null) {
                                C1707880uR5.LIZLLL(dmtTextView4);
                            }
                        } else if (IMExtensionsKt.isNonNullOrEmpty(strLJIJJ) && IMExtensionsKt.isNonNullOrEmpty(strLJIJJLI)) {
                            DmtTextView dmtTextView5 = this.W4;
                            if (dmtTextView5 != null) {
                                C1707880uR5.LIZLLL(dmtTextView5);
                            }
                            DmtTextView dmtTextView6 = this.X4;
                            if (dmtTextView6 != null) {
                                C1707880uR5.LJFF(dmtTextView6);
                            }
                            DmtTextView dmtTextView7 = this.Y4;
                            if (dmtTextView7 != null) {
                                C1707880uR5.LJFF(dmtTextView7);
                            }
                            DmtTextView dmtTextView8 = this.X4;
                            if (dmtTextView8 != null) {
                                dmtTextView8.setText(strLJIJJ);
                            }
                            DmtTextView dmtTextView9 = this.Y4;
                            if (dmtTextView9 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('-');
                                sb.append(strLJIJJLI);
                                dmtTextView9.setText(StringBuilderCache.release(sb));
                            }
                        } else {
                            DmtTextView dmtTextView10 = this.W4;
                            if (dmtTextView10 != null) {
                                C1707880uR5.LIZLLL(dmtTextView10);
                            }
                            DmtTextView dmtTextView11 = this.X4;
                            if (dmtTextView11 != null) {
                                C1707880uR5.LIZLLL(dmtTextView11);
                            }
                            DmtTextView dmtTextView12 = this.Y4;
                            if (dmtTextView12 != null) {
                                C1707880uR5.LIZLLL(dmtTextView12);
                            }
                        }
                        T t2 = this.v2;
                        if (t2 != 0) {
                            IMGameShareInviteContent iMGameShareInviteContent4 = (IMGameShareInviteContent) t2.LIZIZ;
                            if (iMGameShareInviteContent4 != null) {
                                packageName = iMGameShareInviteContent4.getPackageName();
                            } else {
                                packageName = null;
                            }
                            if (IMExtensionsKt.isNonNullOrEmpty(packageName) && (iMGameShareInviteContent3 = (IMGameShareInviteContent) t2.LIZIZ) != null && iMGameShareInviteContent3.getShouldCheckAppExists() && !ToolUtils.isInstalledApp(this.itemView.getContext(), packageName)) {
                                DmtTextView dmtTextView13 = this.Z4;
                                if (dmtTextView13 != null) {
                                    dmtTextView13.setText(this.itemView.getContext().getString(R.string.__res_0x7f114026));
                                }
                                DmtTextView dmtTextView14 = this.V4;
                                if (dmtTextView14 != null) {
                                    C1733210v5w c1733210v5w4 = (C1733210v5w) this.v2;
                                    if (c1733210v5w4 != null) {
                                        strLJIILJJIL = c1733210v5w4.LJIILJJIL();
                                    } else {
                                        strLJIILJJIL = null;
                                    }
                                    dmtTextView14.setText(strLJIILJJIL);
                                }
                            } else {
                                T t3 = this.v2;
                                if (t3 != 0 && (iMGameShareInviteContent2 = (IMGameShareInviteContent) t3.LIZIZ) != null && (extra = iMGameShareInviteContent2.getExtra()) != null) {
                                    strLIZLLL = extra.get("room_info");
                                } else {
                                    strLIZLLL = null;
                                }
                                DmtTextView dmtTextView15 = this.Z4;
                                if (dmtTextView15 != null) {
                                    if ((strLIZLLL == null || strLIZLLL.length() == 0) && (strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL()) == null) {
                                        strLIZLLL = "";
                                    }
                                    dmtTextView15.setText(strLIZLLL);
                                }
                                DmtTextView dmtTextView16 = this.V4;
                                if (dmtTextView16 != null) {
                                    C1733210v5w c1733210v5w5 = (C1733210v5w) this.v2;
                                    if (c1733210v5w5 != null) {
                                        strLJIJI = c1733210v5w5.LJIJI();
                                    } else {
                                        strLJIJI = null;
                                    }
                                    dmtTextView16.setText(strLJIJI);
                                }
                            }
                        }
                        T t4 = this.v2;
                        if (t4 != 0 && (iMGameShareInviteContent = (IMGameShareInviteContent) t4.LIZIZ) != null) {
                            coverUrl = iMGameShareInviteContent.getCoverUrl();
                        }
                        if (!TextUtils.isEmpty(coverUrl)) {
                            C555440Ljf c555440Ljf = new C555440Ljf(this.U4);
                            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                            frescoLoadParams.LIZLLL = coverUrl;
                            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                            c555440Ljf.LIZ("cause_MLBBGameShareInviteVH");
                            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_game_invite);
                            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                            frescoLoadParams2.LJJIIZ = drawable;
                            ImFrescoHelper.loadFresco(frescoLoadParams2);
                        } else {
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.U4);
                            c555440Ljf2.LIZ.LJ = R.drawable.im_msg_game_default;
                            c555440Ljf2.LIZ("cause_MLBBGameShareInviteVH2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.mlbb.MLBBGameShareInviteVH$bindClickHandle$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, MLBBGameShareInviteVH$bindClickHandle$1.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(MLBBGameShareInviteVH$bindClickHandle$1 mLBBGameShareInviteVH$bindClickHandle$1, View view) {
                                    IMGameShareInviteContent iMGameShareInviteContent5;
                                    C2248431Csg c2248431Csg = mLBBGameShareInviteVH$bindClickHandle$1.a;
                                    BaseContent baseContent = c2248431Csg.C1;
                                    String simpleName = null;
                                    if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent5 = (IMGameShareInviteContent) baseContent) != null) {
                                        List<String> list = OpenPlatformSchemaUtils.LIZ;
                                        Context context = c2248431Csg.itemView.getContext();
                                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                        OpenPlatformSchemaUtils.LIZ((Activity) context, iMGameShareInviteContent5).doOnNext(new AConsumerS121S0100000_34(new ALambdaS520S0200000_48(c2248431Csg, iMGameShareInviteContent5, 54), 93)).onErrorResumeNext(Observable.empty()).subscribe();
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(mLBBGameShareInviteVH$bindClickHandle$1.toString());
                                            sb2.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.gam34.mlbb.MLBBGameShareInviteVH$bindClickHandle$1", "com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_mlbb_MLBBGameShareInviteVH$bindClickHandle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                };
            }
        };
        abstractC1704780uM512.LIZ = false;
        linkedHashMap3.put(numValueOf28, abstractC1704780uM512);
        linkedHashMap2.put(Integer.valueOf(iLIZ14), "MLBBGameShareData");
        linkedHashMap2.put(Integer.valueOf(i14), "MLBBGameShareData");
        int iLIZ15 = LIZ();
        int i15 = iLIZ15 + 1;
        linkedHashMap.put(C0MME.class, new Pair(Integer.valueOf(iLIZ15), Integer.valueOf(i15)));
        Integer numValueOf29 = Integer.valueOf(iLIZ15);
        AbstractC1704780uM5<C0MMA> abstractC1704780uM513 = new AbstractC1704780uM5<C0MMA>() { // from class: X.0MgN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MME>(itemView) { // from class: X.0MMA
                    public TextView U4;
                    public TextView V4;
                    public RemoteImageView W4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        String str;
                        super.onAttachedToWindow();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (x3(Z2())) {
                            str = "group";
                        } else {
                            str = "private";
                        }
                        eventMapBuilderNewBuilder.appendParam("chat_type", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("cloud_game_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.game.CloudGameInviteViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.game.CloudGameInviteViewHolder", "onAttachedToWindow", "()V", "0");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.W4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            C0MMB.LIZ((FragmentActivity) context);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 305));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMF
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC577610MeK
                    public final void i2(InterfaceC1702790uIs interfaceC1702790uIs, int i16, List payloads) {
                        String title;
                        C0MXR item = (C0MXR) interfaceC1702790uIs;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.i2(item, i16, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                            if (iMCloudGameInviteContent != null) {
                                title = iMCloudGameInviteContent.getTitle(false);
                            } else {
                                title = null;
                            }
                            textView.setText(title);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC577610MeK
                    public final void j2(InterfaceC1702790uIs interfaceC1702790uIs, int i16, List payloads) {
                        String title;
                        C0MXR item = (C0MXR) interfaceC1702790uIs;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.j2(item, i16, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                            if (iMCloudGameInviteContent != null) {
                                title = iMCloudGameInviteContent.getTitle(true);
                            } else {
                                title = null;
                            }
                            textView.setText(title);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i16, List payloads) throws Resources.NotFoundException {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                        String string;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i16, payloads);
                        IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                        if (iMCloudGameInviteContent != null) {
                            TextView textView = this.V4;
                            if (textView != null) {
                                if (iMCloudGameInviteContent.getUIStatus() == -2) {
                                    string = ApplicationHolder.getResources().getString(R.string.__res_0x7f114a52);
                                    Intrinsics.checkNotNull(string);
                                } else {
                                    string = ApplicationHolder.getResources().getString(R.string.__res_0x7f1149cf);
                                    Intrinsics.checkNotNull(string);
                                }
                                textView.setText(string);
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                int uIStatus = iMCloudGameInviteContent.getUIStatus();
                                boolean z = this.g2;
                                if (uIStatus == -2) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
                                } else {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
                                }
                                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            }
                            if (!TextUtils.isEmpty(iMCloudGameInviteContent.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.W4);
                                c555440Ljf.LIZ.LIZLLL = iMCloudGameInviteContent.getCoverImg();
                                c555440Ljf.LIZ("cause_CloudGameInviteViewHolder");
                                c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                            }
                            if (iMCloudGameInviteContent.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String gameId = iMCloudGameInviteContent.getGameId();
                                String roomId = iMCloudGameInviteContent.getRoomId();
                                c1b0s.getClass();
                                C1B0S.LIZ(conversationId, uuid, gameId, roomId);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM513.LIZ = true;
        linkedHashMap3.put(numValueOf29, abstractC1704780uM513);
        Integer numValueOf30 = Integer.valueOf(i15);
        AbstractC1704780uM5<C0MMA> abstractC1704780uM514 = new AbstractC1704780uM5<C0MMA>() { // from class: X.0MgN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MME>(itemView) { // from class: X.0MMA
                    public TextView U4;
                    public TextView V4;
                    public RemoteImageView W4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        String str;
                        super.onAttachedToWindow();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (x3(Z2())) {
                            str = "group";
                        } else {
                            str = "private";
                        }
                        eventMapBuilderNewBuilder.appendParam("chat_type", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("cloud_game_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.game.CloudGameInviteViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.game.CloudGameInviteViewHolder", "onAttachedToWindow", "()V", "0");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.W4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            C0MMB.LIZ((FragmentActivity) context);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 305));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMF
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC577610MeK
                    public final void i2(InterfaceC1702790uIs interfaceC1702790uIs, int i16, List payloads) {
                        String title;
                        C0MXR item = (C0MXR) interfaceC1702790uIs;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.i2(item, i16, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                            if (iMCloudGameInviteContent != null) {
                                title = iMCloudGameInviteContent.getTitle(false);
                            } else {
                                title = null;
                            }
                            textView.setText(title);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC577610MeK
                    public final void j2(InterfaceC1702790uIs interfaceC1702790uIs, int i16, List payloads) {
                        String title;
                        C0MXR item = (C0MXR) interfaceC1702790uIs;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.j2(item, i16, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                            if (iMCloudGameInviteContent != null) {
                                title = iMCloudGameInviteContent.getTitle(true);
                            } else {
                                title = null;
                            }
                            textView.setText(title);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i16, List payloads) throws Resources.NotFoundException {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                        String string;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i16, payloads);
                        IMCloudGameInviteContent iMCloudGameInviteContent = (IMCloudGameInviteContent) item.LIZIZ;
                        if (iMCloudGameInviteContent != null) {
                            TextView textView = this.V4;
                            if (textView != null) {
                                if (iMCloudGameInviteContent.getUIStatus() == -2) {
                                    string = ApplicationHolder.getResources().getString(R.string.__res_0x7f114a52);
                                    Intrinsics.checkNotNull(string);
                                } else {
                                    string = ApplicationHolder.getResources().getString(R.string.__res_0x7f1149cf);
                                    Intrinsics.checkNotNull(string);
                                }
                                textView.setText(string);
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                int uIStatus = iMCloudGameInviteContent.getUIStatus();
                                boolean z = this.g2;
                                if (uIStatus == -2) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
                                } else {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
                                }
                                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            }
                            if (!TextUtils.isEmpty(iMCloudGameInviteContent.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.W4);
                                c555440Ljf.LIZ.LIZLLL = iMCloudGameInviteContent.getCoverImg();
                                c555440Ljf.LIZ("cause_CloudGameInviteViewHolder");
                                c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                            }
                            if (iMCloudGameInviteContent.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String gameId = iMCloudGameInviteContent.getGameId();
                                String roomId = iMCloudGameInviteContent.getRoomId();
                                c1b0s.getClass();
                                C1B0S.LIZ(conversationId, uuid, gameId, roomId);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM514.LIZ = false;
        linkedHashMap3.put(numValueOf30, abstractC1704780uM514);
        linkedHashMap2.put(Integer.valueOf(iLIZ15), "CloudGameInviteData");
        linkedHashMap2.put(Integer.valueOf(i15), "CloudGameInviteData");
        int iLIZ16 = LIZ();
        int i16 = iLIZ16 + 1;
        linkedHashMap.put(C0MMM.class, new Pair(Integer.valueOf(iLIZ16), Integer.valueOf(i16)));
        Integer numValueOf31 = Integer.valueOf(iLIZ16);
        AbstractC1704780uM5<C0MMH> abstractC1704780uM515 = new AbstractC1704780uM5<C0MMH>() { // from class: X.0MgG
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(82);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MMM>(itemView) { // from class: X.0MMH
                    public TextView U4;
                    public TextView V4;
                    public RemoteImageView W4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.W4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            C0MMB.LIZ((FragmentActivity) context);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 306));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMJ
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // X.AbstractC577610MeK
                    public final void i2(InterfaceC1702790uIs item, int i17, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.i2(item, i17, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402b));
                        }
                    }

                    @Override // X.AbstractC577610MeK
                    public final void j2(InterfaceC1702790uIs item, int i17, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.j2(item, i17, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402d));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i17, List payloads) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i17, payloads);
                        IMGameInviteV2Content iMGameInviteV2Content = (IMGameInviteV2Content) item.LIZIZ;
                        if (iMGameInviteV2Content != null) {
                            TextView textView = this.V4;
                            if (textView != null) {
                                textView.setText(C0MMI.LIZ(iMGameInviteV2Content.getStatus()));
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                textView2.setTextColor(C0MMI.LIZIZ(context, iMGameInviteV2Content.getStatus(), this.g2));
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.W4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
                            } else if (!TextUtils.isEmpty(iMGameInviteV2Content.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.W4);
                                String coverImg = iMGameInviteV2Content.getCoverImg();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LIZLLL = coverImg;
                                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                                c555440Ljf.LIZ("cause_GameInviteV2ViewHolder");
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                                frescoLoadParams2.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                            }
                            if (iMGameInviteV2Content.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String roomInfo = iMGameInviteV2Content.getRoomInfo();
                                c1b0s.getClass();
                                C1B0S.LIZLLL(conversationId, uuid, roomInfo);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM515.LIZ = true;
        linkedHashMap3.put(numValueOf31, abstractC1704780uM515);
        Integer numValueOf32 = Integer.valueOf(i16);
        AbstractC1704780uM5<C0MMH> abstractC1704780uM516 = new AbstractC1704780uM5<C0MMH>() { // from class: X.0MgG
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(82);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MMM>(itemView) { // from class: X.0MMH
                    public TextView U4;
                    public TextView V4;
                    public RemoteImageView W4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.W4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            C0MMB.LIZ((FragmentActivity) context);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 306));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMJ
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // X.AbstractC577610MeK
                    public final void i2(InterfaceC1702790uIs item, int i17, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.i2(item, i17, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402b));
                        }
                    }

                    @Override // X.AbstractC577610MeK
                    public final void j2(InterfaceC1702790uIs item, int i17, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.j2(item, i17, payloads);
                        TextView textView = this.U4;
                        if (textView != null) {
                            textView.setText(ApplicationHolder.getResources().getString(R.string.__res_0x7f11402d));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i17, List payloads) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i17, payloads);
                        IMGameInviteV2Content iMGameInviteV2Content = (IMGameInviteV2Content) item.LIZIZ;
                        if (iMGameInviteV2Content != null) {
                            TextView textView = this.V4;
                            if (textView != null) {
                                textView.setText(C0MMI.LIZ(iMGameInviteV2Content.getStatus()));
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                textView2.setTextColor(C0MMI.LIZIZ(context, iMGameInviteV2Content.getStatus(), this.g2));
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.W4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
                            } else if (!TextUtils.isEmpty(iMGameInviteV2Content.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.W4);
                                String coverImg = iMGameInviteV2Content.getCoverImg();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LIZLLL = coverImg;
                                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                                c555440Ljf.LIZ("cause_GameInviteV2ViewHolder");
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                                frescoLoadParams2.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                            }
                            if (iMGameInviteV2Content.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String roomInfo = iMGameInviteV2Content.getRoomInfo();
                                c1b0s.getClass();
                                C1B0S.LIZLLL(conversationId, uuid, roomInfo);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM516.LIZ = false;
        linkedHashMap3.put(numValueOf32, abstractC1704780uM516);
        linkedHashMap2.put(Integer.valueOf(iLIZ16), "GameInviteV2Data");
        linkedHashMap2.put(Integer.valueOf(i16), "GameInviteV2Data");
        int iLIZ17 = LIZ();
        int i17 = iLIZ17 + 1;
        linkedHashMap.put(C575690MbE.class, new Pair(Integer.valueOf(iLIZ17), Integer.valueOf(i17)));
        Integer numValueOf33 = Integer.valueOf(iLIZ17);
        AbstractC1704780uM5<C575660MbB> abstractC1704780uM517 = new AbstractC1704780uM5<C575660MbB>() { // from class: X.0MgH
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(79);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C575690MbE>(itemView) { // from class: X.0MbB
                    public TextView M4;
                    public TextView N4;
                    public RemoteImageView O4;
                    public IMGameViewModel P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            this.P4 = C0MMB.LIZ((FragmentActivity) context);
                        }
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 307));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MbD
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i18, List payloads) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i18, payloads);
                        IMGameInviteContent iMGameInviteContent = (IMGameInviteContent) item.LIZIZ;
                        if (iMGameInviteContent != null) {
                            TextView textView = this.M4;
                            if (textView != null) {
                                textView.setText(iMGameInviteContent.getTitle());
                            }
                            TextView textView2 = this.N4;
                            if (textView2 != null) {
                                textView2.setText(C575670MbC.LIZ(iMGameInviteContent.getStatus()));
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                textView2.setTextColor(C575670MbC.LIZIZ(iMGameInviteContent.getStatus(), context));
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.O4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
                            } else if (!TextUtils.isEmpty(iMGameInviteContent.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
                                String coverImg = iMGameInviteContent.getCoverImg();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LIZLLL = coverImg;
                                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                                c555440Ljf.LIZ("cause_GameInviteViewHolder");
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                                frescoLoadParams2.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                            }
                            if (iMGameInviteContent.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String gameId = iMGameInviteContent.getGameId();
                                String roomInfo = iMGameInviteContent.getRoomInfo();
                                c1b0s.getClass();
                                C1B0S.LIZIZ(conversationId, uuid, gameId, roomInfo);
                            }
                            IMGameViewModel iMGameViewModel = this.P4;
                            if (iMGameViewModel != null) {
                                iMGameViewModel.Yk1(iMGameInviteContent.getGameId(), iMGameInviteContent.getRoomInfo());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM517.LIZ = true;
        linkedHashMap3.put(numValueOf33, abstractC1704780uM517);
        Integer numValueOf34 = Integer.valueOf(i17);
        AbstractC1704780uM5<C575660MbB> abstractC1704780uM518 = new AbstractC1704780uM5<C575660MbB>() { // from class: X.0MgH
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(79);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C575690MbE>(itemView) { // from class: X.0MbB
                    public TextView M4;
                    public TextView N4;
                    public RemoteImageView O4;
                    public IMGameViewModel P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
                        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
                        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
                        if (this.itemView.getContext() instanceof FragmentActivity) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            this.P4 = C0MMB.LIZ((FragmentActivity) context);
                        }
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 307));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MbD
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i18, List payloads) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i18, payloads);
                        IMGameInviteContent iMGameInviteContent = (IMGameInviteContent) item.LIZIZ;
                        if (iMGameInviteContent != null) {
                            TextView textView = this.M4;
                            if (textView != null) {
                                textView.setText(iMGameInviteContent.getTitle());
                            }
                            TextView textView2 = this.N4;
                            if (textView2 != null) {
                                textView2.setText(C575670MbC.LIZ(iMGameInviteContent.getStatus()));
                                Context context = this.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                textView2.setTextColor(C575670MbC.LIZIZ(iMGameInviteContent.getStatus(), context));
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.O4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
                            } else if (!TextUtils.isEmpty(iMGameInviteContent.getCoverImg())) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
                                String coverImg = iMGameInviteContent.getCoverImg();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LIZLLL = coverImg;
                                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                                c555440Ljf.LIZ("cause_GameInviteViewHolder");
                                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                                frescoLoadParams2.LJJIIZ = drawable;
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                            }
                            if (iMGameInviteContent.needUpdateStatus()) {
                                C1B0S c1b0s = C1B0S.LIZ;
                                String conversationId = Z2().getConversationId();
                                String uuid = Z2().getUuid();
                                String gameId = iMGameInviteContent.getGameId();
                                String roomInfo = iMGameInviteContent.getRoomInfo();
                                c1b0s.getClass();
                                C1B0S.LIZIZ(conversationId, uuid, gameId, roomInfo);
                            }
                            IMGameViewModel iMGameViewModel = this.P4;
                            if (iMGameViewModel != null) {
                                iMGameViewModel.Yk1(iMGameInviteContent.getGameId(), iMGameInviteContent.getRoomInfo());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM518.LIZ = false;
        linkedHashMap3.put(numValueOf34, abstractC1704780uM518);
        linkedHashMap2.put(Integer.valueOf(iLIZ17), "GameInviteData");
        linkedHashMap2.put(Integer.valueOf(i17), "GameInviteData");
        int iLIZ18 = LIZ();
        int i18 = iLIZ18 + 1;
        linkedHashMap.put(C577250Mdk.class, new Pair(Integer.valueOf(iLIZ18), Integer.valueOf(i18)));
        Integer numValueOf35 = Integer.valueOf(iLIZ18);
        AbstractC1704780uM5<C577200Mdf> abstractC1704780uM519 = new AbstractC1704780uM5<C577200Mdf>() { // from class: X.0MgI
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(24);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C577250Mdk>(itemView) { // from class: X.0Mdf
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0100000_2(this, 4692));
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0144 A[LOOP:0: B:57:0x013e->B:59:0x0144, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x015d  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0160  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x0163  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x0194  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onAttachedToWindow() {
                        /*
                            Method dump skipped, instructions count: 553
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C577200Mdf.onAttachedToWindow():void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0Mdh
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r11, int r12, java.util.List r13) {
                        /*
                            Method dump skipped, instructions count: 330
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C577200Mdf.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM519.LIZ = true;
        linkedHashMap3.put(numValueOf35, abstractC1704780uM519);
        Integer numValueOf36 = Integer.valueOf(i18);
        AbstractC1704780uM5<C577200Mdf> abstractC1704780uM520 = new AbstractC1704780uM5<C577200Mdf>() { // from class: X.0MgI
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(24);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C577250Mdk>(itemView) { // from class: X.0Mdf
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0100000_2(this, 4692));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        /*
                            Method dump skipped, instructions count: 553
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C577200Mdf.onAttachedToWindow():void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0Mdh
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 330
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C577200Mdf.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM520.LIZ = false;
        linkedHashMap3.put(numValueOf36, abstractC1704780uM520);
        linkedHashMap2.put(Integer.valueOf(iLIZ18), "ShareMiniAppData");
        linkedHashMap2.put(Integer.valueOf(i18), "ShareMiniAppData");
        int iLIZ19 = LIZ();
        int i19 = iLIZ19 + 1;
        linkedHashMap.put(C0MK6.class, new Pair(Integer.valueOf(iLIZ19), Integer.valueOf(i19)));
        Integer numValueOf37 = Integer.valueOf(iLIZ19);
        AbstractC1704780uM5<NewShootTogetherViewHolder> abstractC1704780uM521 = new AbstractC1704780uM5<NewShootTogetherViewHolder>() { // from class: X.0Me8
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1bb5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(153);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new NewShootTogetherViewHolder(itemView);
            }
        };
        abstractC1704780uM521.LIZ = true;
        linkedHashMap3.put(numValueOf37, abstractC1704780uM521);
        Integer numValueOf38 = Integer.valueOf(i19);
        AbstractC1704780uM5<NewShootTogetherViewHolder> abstractC1704780uM522 = new AbstractC1704780uM5<NewShootTogetherViewHolder>() { // from class: X.0Me8
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1bb5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(153);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new NewShootTogetherViewHolder(itemView);
            }
        };
        abstractC1704780uM522.LIZ = false;
        linkedHashMap3.put(numValueOf38, abstractC1704780uM522);
        linkedHashMap2.put(Integer.valueOf(iLIZ19), "NewShootTogetherData");
        linkedHashMap2.put(Integer.valueOf(i19), "NewShootTogetherData");
        int iLIZ20 = LIZ();
        int i20 = iLIZ20 + 1;
        linkedHashMap.put(C0MK9.class, new Pair(Integer.valueOf(iLIZ20), Integer.valueOf(i20)));
        Integer numValueOf39 = Integer.valueOf(iLIZ20);
        AbstractC1704780uM5<C569590MFm> abstractC1704780uM523 = new AbstractC1704780uM5<C569590MFm>() { // from class: X.0MgE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(141);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C569590MFm(itemView);
            }
        };
        abstractC1704780uM523.LIZ = true;
        linkedHashMap3.put(numValueOf39, abstractC1704780uM523);
        Integer numValueOf40 = Integer.valueOf(i20);
        AbstractC1704780uM5<C569590MFm> abstractC1704780uM524 = new AbstractC1704780uM5<C569590MFm>() { // from class: X.0MgE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(141);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C569590MFm(itemView);
            }
        };
        abstractC1704780uM524.LIZ = false;
        linkedHashMap3.put(numValueOf40, abstractC1704780uM524);
        linkedHashMap2.put(Integer.valueOf(iLIZ20), "ShootTogetherData");
        linkedHashMap2.put(Integer.valueOf(i20), "ShootTogetherData");
        int iLIZ21 = LIZ();
        int i21 = iLIZ21 + 1;
        linkedHashMap.put(C0MKA.class, new Pair(Integer.valueOf(iLIZ21), Integer.valueOf(i21)));
        Integer numValueOf41 = Integer.valueOf(iLIZ21);
        AbstractC1704780uM5<LiveMatrixInvitationViewHolder> abstractC1704780uM525 = new AbstractC1704780uM5<LiveMatrixInvitationViewHolder>() { // from class: X.0MgF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ea;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(119);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new LiveMatrixInvitationViewHolder(itemView);
            }
        };
        abstractC1704780uM525.LIZ = true;
        linkedHashMap3.put(numValueOf41, abstractC1704780uM525);
        Integer numValueOf42 = Integer.valueOf(i21);
        AbstractC1704780uM5<LiveMatrixInvitationViewHolder> abstractC1704780uM526 = new AbstractC1704780uM5<LiveMatrixInvitationViewHolder>() { // from class: X.0MgF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ea;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(119);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new LiveMatrixInvitationViewHolder(itemView);
            }
        };
        abstractC1704780uM526.LIZ = false;
        linkedHashMap3.put(numValueOf42, abstractC1704780uM526);
        linkedHashMap2.put(Integer.valueOf(iLIZ21), "LiveMatrixInvitationMsgData");
        linkedHashMap2.put(Integer.valueOf(i21), "LiveMatrixInvitationMsgData");
        int iLIZ22 = LIZ();
        int i22 = iLIZ22 + 1;
        linkedHashMap.put(C1704720uLz.class, new Pair(Integer.valueOf(iLIZ22), Integer.valueOf(i22)));
        Integer numValueOf43 = Integer.valueOf(iLIZ22);
        AbstractC1704780uM5<ShareLiveViewHolder> abstractC1704780uM527 = new AbstractC1704780uM5<ShareLiveViewHolder>() { // from class: X.0uLX
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b9;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareLiveViewHolder(itemView);
            }
        };
        abstractC1704780uM527.LIZ = true;
        linkedHashMap3.put(numValueOf43, abstractC1704780uM527);
        Integer numValueOf44 = Integer.valueOf(i22);
        AbstractC1704780uM5<ShareLiveViewHolder> abstractC1704780uM528 = new AbstractC1704780uM5<ShareLiveViewHolder>() { // from class: X.0uLX
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b9;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareLiveViewHolder(itemView);
            }
        };
        abstractC1704780uM528.LIZ = false;
        linkedHashMap3.put(numValueOf44, abstractC1704780uM528);
        linkedHashMap2.put(Integer.valueOf(iLIZ22), "ShareLiveData");
        linkedHashMap2.put(Integer.valueOf(i22), "ShareLiveData");
        int iLIZ23 = LIZ();
        int i23 = iLIZ23 + 1;
        linkedHashMap.put(C1704710uLy.class, new Pair(Integer.valueOf(iLIZ23), Integer.valueOf(i23)));
        Integer numValueOf45 = Integer.valueOf(iLIZ23);
        AbstractC1704780uM5<C1747280vSd> abstractC1704780uM529 = new AbstractC1704780uM5<C1747280vSd>() { // from class: X.0uLY
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C1704710uLy>(itemView) { // from class: X.0vSd
                    public final TextView M4;
                    public final InterceptTouchLinearLayout N4;
                    public final C1747320vSh O4;
                    public double P4;
                    public String Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        C1754270vdu.LJII().LJFF(this.P4, this.Q4);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - (((int) textView.getContext().getResources().getDimension(R.dimen.__res_0x7f070648)) * 2));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchLinearLayout interceptTouchLinearLayout = this.N4;
                        if (interceptTouchLinearLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchLinearLayout.setIntercept(z);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
                        this.N4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
                        this.O4 = (C1747320vSh) InjectionViewModelKt.LIZJ(this, "text_push_guide_manager");
                        this.Q4 = "";
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1754270vdu.LJFF().LJJIIJ();
                        return super.P3(message, baseContent);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i24, List payloads) {
                        double dDoubleValue;
                        CenterImageSpan centerImageSpan;
                        String pushContent;
                        Drawable drawableLIZIZ;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i24, payloads);
                        TextPushGuideContent textPushGuideContent = (TextPushGuideContent) item.LIZIZ;
                        if (textPushGuideContent != null) {
                            MessageViewHelper.LIZJ(this.M4, this.itemView.getContext(), isWallpaperFinalSet(), R.color.__res_0x7f060198);
                            String pushKey = textPushGuideContent.getPushKey();
                            if (pushKey == null) {
                                pushKey = "打开消息推送设置";
                            }
                            Double groupId = textPushGuideContent.getGroupId();
                            if (groupId != null) {
                                dDoubleValue = groupId.doubleValue();
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            this.P4 = dDoubleValue;
                            String ruleId = textPushGuideContent.getRuleId();
                            String str = "";
                            if (ruleId == null) {
                                ruleId = "";
                            }
                            this.Q4 = ruleId;
                            String extraStr = textPushGuideContent.getExtraStr();
                            if (extraStr != null) {
                                str = extraStr;
                            }
                            Fragment fragment = null;
                            if (C581150Mk2.LIZ && (drawableLIZIZ = UIManager.LIZIZ()) != null) {
                                centerImageSpan = new CenterImageSpan(drawableLIZIZ);
                                float f = 16;
                                centerImageSpan.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("  ");
                                sb.append(textPushGuideContent.getPushContent());
                                pushContent = StringBuilderCache.release(sb);
                            } else {
                                centerImageSpan = null;
                                pushContent = textPushGuideContent.getPushContent();
                            }
                            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(pushContent);
                            if (centerImageSpan != null) {
                                spannableNewSpannable.setSpan(centerImageSpan, 0, 1, 33);
                            }
                            int iLJI = MessageViewHelper.LJI(this.itemView.getContext(), isWallpaperFinalSet());
                            C1747320vSh c1747320vSh = this.O4;
                            if (c1747320vSh != null) {
                                fragment = c1747320vSh.e;
                            }
                            C1747300vSf c1747300vSf = new C1747300vSf(iLJI, fragment, Double.valueOf(this.P4), str, this.Q4);
                            Intrinsics.checkNotNull(spannableNewSpannable);
                            for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, iIndexOf$default + pushKey.length(), false, 4, (Object) null)) {
                                spannableNewSpannable.setSpan(c1747300vSf, iIndexOf$default, pushKey.length() + iIndexOf$default, 33);
                            }
                            TextView textView = this.M4;
                            if (textView != null) {
                                textView.setVisibility(0);
                            }
                            TextView textView2 = this.M4;
                            if (textView2 != null) {
                                textView2.setText(spannableNewSpannable);
                            }
                            TextView textView3 = this.M4;
                            if (textView3 != null) {
                                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM529.LIZ = true;
        linkedHashMap3.put(numValueOf45, abstractC1704780uM529);
        Integer numValueOf46 = Integer.valueOf(i23);
        AbstractC1704780uM5<C1747280vSd> abstractC1704780uM530 = new AbstractC1704780uM5<C1747280vSd>() { // from class: X.0uLY
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C1704710uLy>(itemView) { // from class: X.0vSd
                    public final TextView M4;
                    public final InterceptTouchLinearLayout N4;
                    public final C1747320vSh O4;
                    public double P4;
                    public String Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        C1754270vdu.LJII().LJFF(this.P4, this.Q4);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - (((int) textView.getContext().getResources().getDimension(R.dimen.__res_0x7f070648)) * 2));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchLinearLayout interceptTouchLinearLayout = this.N4;
                        if (interceptTouchLinearLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchLinearLayout.setIntercept(z);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
                        this.N4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
                        this.O4 = (C1747320vSh) InjectionViewModelKt.LIZJ(this, "text_push_guide_manager");
                        this.Q4 = "";
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1754270vdu.LJFF().LJJIIJ();
                        return super.P3(message, baseContent);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i24, List payloads) {
                        double dDoubleValue;
                        CenterImageSpan centerImageSpan;
                        String pushContent;
                        Drawable drawableLIZIZ;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i24, payloads);
                        TextPushGuideContent textPushGuideContent = (TextPushGuideContent) item.LIZIZ;
                        if (textPushGuideContent != null) {
                            MessageViewHelper.LIZJ(this.M4, this.itemView.getContext(), isWallpaperFinalSet(), R.color.__res_0x7f060198);
                            String pushKey = textPushGuideContent.getPushKey();
                            if (pushKey == null) {
                                pushKey = "打开消息推送设置";
                            }
                            Double groupId = textPushGuideContent.getGroupId();
                            if (groupId != null) {
                                dDoubleValue = groupId.doubleValue();
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            this.P4 = dDoubleValue;
                            String ruleId = textPushGuideContent.getRuleId();
                            String str = "";
                            if (ruleId == null) {
                                ruleId = "";
                            }
                            this.Q4 = ruleId;
                            String extraStr = textPushGuideContent.getExtraStr();
                            if (extraStr != null) {
                                str = extraStr;
                            }
                            Fragment fragment = null;
                            if (C581150Mk2.LIZ && (drawableLIZIZ = UIManager.LIZIZ()) != null) {
                                centerImageSpan = new CenterImageSpan(drawableLIZIZ);
                                float f = 16;
                                centerImageSpan.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("  ");
                                sb.append(textPushGuideContent.getPushContent());
                                pushContent = StringBuilderCache.release(sb);
                            } else {
                                centerImageSpan = null;
                                pushContent = textPushGuideContent.getPushContent();
                            }
                            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(pushContent);
                            if (centerImageSpan != null) {
                                spannableNewSpannable.setSpan(centerImageSpan, 0, 1, 33);
                            }
                            int iLJI = MessageViewHelper.LJI(this.itemView.getContext(), isWallpaperFinalSet());
                            C1747320vSh c1747320vSh = this.O4;
                            if (c1747320vSh != null) {
                                fragment = c1747320vSh.e;
                            }
                            C1747300vSf c1747300vSf = new C1747300vSf(iLJI, fragment, Double.valueOf(this.P4), str, this.Q4);
                            Intrinsics.checkNotNull(spannableNewSpannable);
                            for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableNewSpannable, pushKey, iIndexOf$default + pushKey.length(), false, 4, (Object) null)) {
                                spannableNewSpannable.setSpan(c1747300vSf, iIndexOf$default, pushKey.length() + iIndexOf$default, 33);
                            }
                            TextView textView = this.M4;
                            if (textView != null) {
                                textView.setVisibility(0);
                            }
                            TextView textView2 = this.M4;
                            if (textView2 != null) {
                                textView2.setText(spannableNewSpannable);
                            }
                            TextView textView3 = this.M4;
                            if (textView3 != null) {
                                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM530.LIZ = false;
        linkedHashMap3.put(numValueOf46, abstractC1704780uM530);
        linkedHashMap2.put(Integer.valueOf(iLIZ23), "TextPushGuideData");
        linkedHashMap2.put(Integer.valueOf(i23), "TextPushGuideData");
        int iLIZ24 = LIZ();
        int i24 = iLIZ24 + 1;
        linkedHashMap.put(C1704460uLZ.class, new Pair(Integer.valueOf(iLIZ24), Integer.valueOf(i24)));
        Integer numValueOf47 = Integer.valueOf(iLIZ24);
        AbstractC1704780uM5<C1747290vSe> abstractC1704780uM531 = new AbstractC1704780uM5<C1747290vSe>() { // from class: X.0uLP
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9989);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1747290vSe(itemView);
            }
        };
        abstractC1704780uM531.LIZ = true;
        linkedHashMap3.put(numValueOf47, abstractC1704780uM531);
        Integer numValueOf48 = Integer.valueOf(i24);
        AbstractC1704780uM5<C1747290vSe> abstractC1704780uM532 = new AbstractC1704780uM5<C1747290vSe>() { // from class: X.0uLP
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9989);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1747290vSe(itemView);
            }
        };
        abstractC1704780uM532.LIZ = false;
        linkedHashMap3.put(numValueOf48, abstractC1704780uM532);
        linkedHashMap2.put(Integer.valueOf(iLIZ24), "TextPushGuideDataV2");
        linkedHashMap2.put(Integer.valueOf(i24), "TextPushGuideDataV2");
        int iLIZ25 = LIZ();
        int i25 = iLIZ25 + 1;
        linkedHashMap.put(C1703800uKV.class, new Pair(Integer.valueOf(iLIZ25), Integer.valueOf(i25)));
        Integer numValueOf49 = Integer.valueOf(iLIZ25);
        AbstractC1704780uM5<TextRefLiveViewHolder> abstractC1704780uM533 = new AbstractC1704780uM5<TextRefLiveViewHolder>() { // from class: X.0uLQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(145);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextRefLiveViewHolder(itemView);
            }
        };
        abstractC1704780uM533.LIZ = true;
        linkedHashMap3.put(numValueOf49, abstractC1704780uM533);
        Integer numValueOf50 = Integer.valueOf(i25);
        AbstractC1704780uM5<TextRefLiveViewHolder> abstractC1704780uM534 = new AbstractC1704780uM5<TextRefLiveViewHolder>() { // from class: X.0uLQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(145);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextRefLiveViewHolder(itemView);
            }
        };
        abstractC1704780uM534.LIZ = false;
        linkedHashMap3.put(numValueOf50, abstractC1704780uM534);
        linkedHashMap2.put(Integer.valueOf(iLIZ25), "RefLiveData");
        linkedHashMap2.put(Integer.valueOf(i25), "RefLiveData");
    }
}
