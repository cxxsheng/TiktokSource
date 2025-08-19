package X;

import X.C1634230sWI;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300350BjC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(IMicPosTagInfo tagInfo) {
        IRoom value;
        String ownerUserIdString;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        Long lValueOf = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("function_type", TalkRoomLogUtils.LJFF());
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str2 = "anchor";
        } else if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            str2 = "admin";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                str2 = "guest";
            } else {
                str2 = "audience";
            }
        }
        linkedHashMap.put("user_type", str2);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("show_page_name", "seat");
        linkedHashMap.put("tag_type", String.valueOf(tagInfo.getTagType()));
        linkedHashMap.put("resource_name", String.valueOf(tagInfo.getPositionTagName()));
        linkedHashMap.put("resource_type", "ksong");
        linkedHashMap.put("midi_id", "");
        TalkRoomLogUtils.LJLLLLLL(Integer.valueOf(C309430Bxq.LJ()), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_audience_tag_show", linkedHashMap, IRoom.class);
    }

    public static void LIZIZ(final SeatPosTagLabelTextView seatPosTagLabelTextView, IMicPosTagInfo tagInfo, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z, MicSeatScene micSeatScene) {
        IImageModel bgColorImg;
        List<String> urls;
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        if (z && !((Boolean) C0Q6W.G1.getValue(null, C0Q6W.LIZ[368])).booleanValue()) {
            if (seatPosTagLabelTextView != null) {
                seatPosTagLabelTextView.LJIJJLI(8, null, null, null);
                return;
            }
            return;
        }
        if (seatPosTagLabelTextView != null) {
            seatPosTagLabelTextView.LJIJJLI(0, iLinkPlayerInfoBridge, micSeatScene, null);
            seatPosTagLabelTextView.setText(tagInfo.getPositionTagName());
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tagInfo.getTextColor());
            if (seatPosTagLabelTextView != null) {
                seatPosTagLabelTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.lin19", "bilinmic1pos1tagtev", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("text color parse error: ");
            sb.append(tagInfo.getTextColor());
            ALogger.i("LinkMicPosTag", StringBuilderCache.release(sb));
        }
        if (tagInfo.getBgColorImg() != null && (bgColorImg = tagInfo.getBgColorImg()) != null && (urls = bgColorImg.getUrls()) != null && (!urls.isEmpty())) {
            final IImageModel bgColorImg2 = tagInfo.getBgColorImg();
            Intrinsics.checkNotNull(bgColorImg2, "null cannot be cast to non-null type com.bytedance.android.live.api.IImageModel");
            if (seatPosTagLabelTextView != null && bgColorImg2 != null) {
                TimonTransmit.android_view_View_post(seatPosTagLabelTextView, new Runnable() { // from class: com.bytedance.android.live.liveinteract.utils.LinkMicPosTagInfoUtils$loadBackground$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(bgColorImg2);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZJ(seatPosTagLabelTextView))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(seatPosTagLabelTextView, 88), 40), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(seatPosTagLabelTextView, 89), 40));
                    }
                });
                return;
            }
            return;
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tagInfo.getBgColor());
            if (seatPosTagLabelTextView == null) {
                return;
            }
            seatPosTagLabelTextView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f087347));
            Drawable background = seatPosTagLabelTextView.getBackground();
            if (background != null) {
                background.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, PorterDuff.Mode.SRC);
            }
            if (seatPosTagLabelTextView == null) {
                return;
            }
            seatPosTagLabelTextView.setBackground(background);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ut.lin19", "bilinmic1pos1tagtev", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("LinkMicPosTag", "text background color parse error: " + tagInfo.getBgColor());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d0  */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView r14, com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo r15, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r16, android.content.Context r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C300350BjC.LIZ(com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView, com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, android.content.Context, boolean):void");
    }
}
