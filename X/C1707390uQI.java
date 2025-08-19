package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.ExchangeUserInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.RedPacketExchangeCmdModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.widget.AvatarListOverlapView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707390uQI extends BasicViewHolder<C1703830uKY> {
    public final View M4;
    public final TextView N4;
    public final AvatarListOverlapView O4;
    public final RemoteImageView P4;
    public final RemoteImageView Q4;
    public final ImageView R4;
    public final RoundCornerFrameLayout S4;
    public RedPacketExchangeCmdModel T4;
    public CountDownTimer U4;
    public int V4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: X.04oP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1252204oP.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1252204oP viewOnClickListenerC1252204oP, View view) {
                    String simpleName;
                    viewOnClickListenerC1252204oP.getClass();
                    DuxToast.showText(C1740710vI2.LIZJ(), "活动已结束");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1252204oP.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.RedPacketExchangeViewHolder$initView$1", "com_ss_android_ugc_aweme_fund_redpacket_card_RedPacketExchangeViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        CountDownTimer countDownTimer = this.U4;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q4() {
        RedPacketExchangeContent redPacketExchangeContent;
        long jLongValue;
        Long endTime;
        T t2 = this.v2;
        if (t2 != 0) {
            redPacketExchangeContent = (RedPacketExchangeContent) t2.LIZIZ;
        } else {
            redPacketExchangeContent = null;
        }
        if ((redPacketExchangeContent instanceof RedPacketExchangeContent) && redPacketExchangeContent != null && (endTime = redPacketExchangeContent.getEndTime()) != null) {
            jLongValue = endTime.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        if (j > C581710Mkw.LIZ()) {
            CountDownTimer countDownTimer = this.U4;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            final long jLIZ = j - C581710Mkw.LIZ();
            this.U4 = new CountDownTimer(jLIZ) { // from class: X.0uQQ
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.p4(3, null);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    long j3 = j2 / 1000;
                    long j4 = 60;
                    String strO4 = this.LIZ.o4(j3 / j4);
                    String strO42 = this.LIZ.o4(j3 % j4);
                    TextView textView = this.LIZ.N4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strO4);
                    sb.append(':');
                    sb.append(strO42);
                    sb.append(" 分钟后结束");
                    textView.setText(StringBuilderCache.release(sb));
                }
            };
            this.M4.setVisibility(8);
            CountDownTimer countDownTimer2 = this.U4;
            if (countDownTimer2 != null) {
                CallbackContextCarrier.captureAndSet(countDownTimer2);
                countDownTimer2.start();
                return;
            }
            return;
        }
        p4(3, null);
    }

    public final String o4(long j) {
        if (j >= 10) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707390uQI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p5w);
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y0e);
        this.O4 = (AvatarListOverlapView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bco);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.R4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k1i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_4_res_0x7f0a5330);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.S4 = (RoundCornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIT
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

    public final void s4(final RemoteImageView remoteImageView, final String str) {
        if (remoteImageView != null) {
            if (remoteImageView.getWidth() <= 0) {
                TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0uQJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.s4(remoteImageView, str);
                    }
                });
            } else {
                r4(this, remoteImageView, str);
            }
        }
    }

    public final void p4(int i, final RedPacketExchangeCmdModel redPacketExchangeCmdModel) {
        long jLongValue;
        ArrayList arrayList;
        int size;
        List<ExchangeUserInfo> listLIZJ;
        String str;
        boolean z;
        List<ExchangeUserInfo> listLIZJ2;
        List<ExchangeUserInfo> listLIZJ3;
        Message message;
        Map<String, String> localExt;
        Long lLIZ;
        if (redPacketExchangeCmdModel != null && (lLIZ = redPacketExchangeCmdModel.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        String strRelease = null;
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                T t2 = this.v2;
                if (t2 != 0 && (message = t2.LIZ) != null && (localExt = message.getLocalExt()) != null) {
                    str = localExt.get("a:s_awe_red_packet_state");
                } else {
                    str = null;
                }
                if (redPacketExchangeCmdModel != null && (listLIZJ2 = redPacketExchangeCmdModel.LIZJ()) != null) {
                    Iterator<T> it = listLIZJ2.iterator();
                    z = false;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(String.valueOf(((ExchangeUserInfo) it.next()).LIZIZ()), C0FQE.LIZ()) && (listLIZJ3 = redPacketExchangeCmdModel.LIZJ()) != null && listLIZJ3.size() > 1) {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && z) {
                    this.M4.setVisibility(8);
                    CountDownTimer countDownTimer = this.U4;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    RemoteImageView remoteImageView = this.Q4;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    r4(this, this.Q4, "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket/exchange/im_msg_exchange_redpacket.png");
                    ImageView imageView = this.R4;
                    if (imageView != null) {
                        imageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_red_packet_spring_panel_bottom_bg));
                    }
                    this.N4.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f112c55));
                } else {
                    this.M4.setVisibility(0);
                    CountDownTimer countDownTimer2 = this.U4;
                    if (countDownTimer2 != null) {
                        countDownTimer2.cancel();
                    }
                    RemoteImageView remoteImageView2 = this.Q4;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                    ImageView imageView2 = this.R4;
                    if (imageView2 != null) {
                        imageView2.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_red_packet_spring_over_panel_bottom_bg));
                    }
                    this.N4.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f112c54));
                }
            }
        } else {
            if (C581710Mkw.LIZ() >= j) {
                this.V4 = 3;
                p4(3, redPacketExchangeCmdModel);
                return;
            }
            RemoteImageView remoteImageView3 = this.Q4;
            if (remoteImageView3 != null) {
                remoteImageView3.setVisibility(0);
            }
            r4(this, this.Q4, "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket/exchange/im_msg_exchange_redpacket.png");
            ImageView imageView3 = this.R4;
            if (imageView3 != null) {
                imageView3.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_red_packet_spring_panel_bottom_bg));
            }
            this.M4.setVisibility(8);
            CountDownTimer countDownTimer3 = this.U4;
            if (countDownTimer3 != null) {
                countDownTimer3.cancel();
            }
            final long jLIZ = j - C581710Mkw.LIZ();
            CountDownTimer countDownTimer4 = new CountDownTimer(jLIZ) { // from class: X.0uQP
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.p4(3, redPacketExchangeCmdModel);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                    long j3 = j2 / 1000;
                    long j4 = 60;
                    String strO4 = this.LIZ.o4(j3 / j4);
                    String strO42 = this.LIZ.o4(j3 % j4);
                    TextView textView = this.LIZ.N4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strO4);
                    sb.append(':');
                    sb.append(strO42);
                    sb.append(" 分钟后结束");
                    textView.setText(StringBuilderCache.release(sb));
                }
            };
            this.U4 = countDownTimer4;
            CallbackContextCarrier.captureAndSet(countDownTimer4);
            countDownTimer4.start();
        }
        if (redPacketExchangeCmdModel != null && (listLIZJ = redPacketExchangeCmdModel.LIZJ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                arrayList.add(AppImageUri.parse(((ExchangeUserInfo) it2.next()).LIZ()));
            }
        } else {
            arrayList = new ArrayList();
        }
        AvatarListOverlapView avatarListOverlapView = this.O4;
        if (avatarListOverlapView != null) {
            if (arrayList.size() > 4) {
                size = 4;
            } else {
                size = arrayList.size();
            }
            avatarListOverlapView.setMaxAvatarNumber(size);
            avatarListOverlapView.setAvatarSize(32.0f);
            avatarListOverlapView.setZAlignment(1);
            if (arrayList.size() > 4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(arrayList.size() - 4);
                strRelease = StringBuilderCache.release(sb);
            }
            avatarListOverlapView.setLastTipLabel(strRelease);
        }
        this.O4.LIZIZ(arrayList);
    }

    public static void r4(C1707390uQI c1707390uQI, RemoteImageView remoteImageView, String str) {
        Integer num = -1;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        c1707390uQI.getClass();
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            frescoLoadParams.LIZLLL = str;
        }
        if (num != null && num.intValue() > 0) {
            frescoLoadParams.LJ = num.intValue();
        }
        frescoLoadParams.setConfig(config);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009e -> B:25:0x005d). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String localExtValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.r2(item, i, payloads);
        s4(this.P4, "https://sf3-cdn-tos.douyinstatic.com/obj/im-resource/im_exchange_red_packet_cover%403x.png");
        this.P4.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(12.0f, 12.0f, 0.0f, 0.0f));
        int iDp2px = UnitUtils.dp2px(12.0d);
        RoundCornerFrameLayout roundCornerFrameLayout = this.S4;
        if (roundCornerFrameLayout != null) {
            roundCornerFrameLayout.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
        Message message = item.LIZ;
        if (message.getExtValue("a:exchange_rp") != null) {
            this.V4 = 3;
            localExtValue = message.getExtValue("a:exchange_rp");
        } else {
            localExtValue = message.getLocalExtValue("a:exchange_update");
        }
        RedPacketExchangeCmdModel redPacketExchangeCmdModel = this.T4;
        if (redPacketExchangeCmdModel != null && localExtValue == null) {
            Integer numLIZIZ = redPacketExchangeCmdModel.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = this.V4;
            }
            p4(iIntValue, this.T4);
        } else {
            try {
                RedPacketExchangeCmdModel redPacketExchangeCmdModel2 = (RedPacketExchangeCmdModel) GsonUtil.LIZ(localExtValue, RedPacketExchangeCmdModel.class);
                this.T4 = redPacketExchangeCmdModel2;
                if (redPacketExchangeCmdModel2 != null) {
                    Integer numLIZIZ2 = redPacketExchangeCmdModel2.LIZIZ();
                    Intrinsics.checkNotNull(numLIZIZ2);
                    int iIntValue2 = numLIZIZ2.intValue();
                    this.V4 = iIntValue2;
                    p4(iIntValue2, this.T4);
                } else {
                    q4();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red40", "bicom", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "duration_bind");
        C1866710yZG.LJFF("exchange_red_packet_pef", c1849320y7D.builder());
    }
}
