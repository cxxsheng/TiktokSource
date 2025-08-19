package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085410eF6 {
    public static boolean LIZ;
    public static final Set<String> LIZIZ;
    public static final Set<String> LIZJ;
    public static final Set<String> LIZLLL;
    public static final Set<String> LJ;

    static {
        ChannelKey channelKey = ChannelKey.weixin;
        ChannelKey channelKey2 = ChannelKey.weixin_moments;
        ChannelKey channelKey3 = ChannelKey.weibo;
        ChannelKey channelKey4 = ChannelKey.qzone;
        ChannelKey channelKey5 = ChannelKey.qq;
        ChannelKey channelKey6 = ChannelKey.toutiao;
        ChannelKey channelKey7 = ChannelKey.lark;
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{channelKey.getValue(), channelKey2.getValue(), channelKey3.getValue(), channelKey4.getValue(), channelKey5.getValue(), channelKey6.getValue(), channelKey7.getValue(), ChannelKey.copyLink.getValue(), ChannelKey.qrCode.getValue(), "share_offsite", "share_offsite_direct", ChannelKey.copyToken.getValue()});
        LIZIZ = of;
        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(of);
        mutableSet.add(ChannelKey.download.getValue());
        LIZJ = mutableSet;
        Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(of);
        mutableSet2.add(ChannelKey.addWeChatFriends.getValue());
        LIZLLL = mutableSet2;
        LJ = SetsKt__SetsKt.setOf((Object[]) new String[]{channelKey.getValue(), channelKey2.getValue(), channelKey3.getValue(), channelKey4.getValue(), channelKey5.getValue(), channelKey6.getValue(), channelKey7.getValue(), ChannelKey.share_to_daily.getValue()});
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0eDC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0eIV] */
    public static C1084230eDC LIZ(final InterfaceC2238708j8 eventListener, final Aweme aweme, final Bundle extras) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(extras, "extras");
        final ?? r1 = new InterfaceC1084240eDD() { // from class: X.0eIV
            @Override // X.InterfaceC1084240eDD
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                eventListener.onInternalEvent(new C21629419e5(28));
                IMShareIconFlipService.LIZLLL().LIZJ(aweme.getAid());
                PlayableServiceImpl.LJIIIIZZ().LIZ(aweme, null, "close");
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                C1091790ePO.LIZIZ(this, sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                C1084990eEQ c1084990eEQ = new C1084990eEQ(new C1085000eER(aweme, extras, sharePackage, channelKey));
                String str = c1084990eEQ.LJIIIZ;
                if (z) {
                    if (C1085410eF6.LIZIZ.contains(channelKey)) {
                        AwemeShareMobHelper.LIZJ(c1084990eEQ, context);
                        ShareDependService.LIZ.getClass();
                        C1081320e8V.LIZ().LJJIJIIJIL(context, aweme, channelKey, str);
                        EventBusWrapper.post(new C0LND(aweme));
                    }
                    if (C1085410eF6.LIZLLL.contains(channelKey)) {
                        EventBusWrapper.post(new C2079507yY(aweme, channelKey));
                    }
                    boolean z2 = false;
                    if (z) {
                        if (C1085410eF6.LIZJ.contains(channelKey)) {
                            C2244551CmQ c2244551CmQ = new C2244551CmQ();
                            c2244551CmQ.bindModel(new C1087750eIs());
                            C2266301DgP c2266301DgP = new C2266301DgP();
                            c2266301DgP.LIZIZ = aweme.getAid();
                            c2266301DgP.LIZIZ(aweme.isFamiliar());
                            c2266301DgP.LJJJI = 1;
                            c2266301DgP.LIZJ = aweme.getAwemeType();
                            c2266301DgP.LIZ = C16EP.LIZ(str);
                            c2266301DgP.LJJIJIIJIL = VideoHighLightIdsKt.LIZ(aweme);
                            c2244551CmQ.sendRequest(c2266301DgP.LIZ());
                        }
                        if (C1085410eF6.LJ.contains(channelKey)) {
                            RelationService.INSTANCE.feedService().LJIIL(aweme.getAid(), "share");
                            if (!Intrinsics.areEqual(channelKey, ChannelKey.share_to_daily.getValue())) {
                                ShareUtilImpl.LJJJLIIL().recordLastShareType(channelKey);
                            }
                        }
                        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList(ExtraKey.visibleInFirstScreen.getValue());
                        String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                        Aweme aweme2 = aweme;
                        if (stringArrayList != null && stringArrayList.contains(channelKey)) {
                            z2 = true;
                        }
                        AwemeShareMobHelper.LIZLLL(aweme2, string, channelKey, IImShareServiceKt.LIZLLL(sharePackage), z2);
                    }
                }
            }
        };
        return new InterfaceC1084240eDD() { // from class: X.0eDC
            @Override // X.InterfaceC1084240eDD
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                LIZLLL(null, null, sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                r1.LIZ(context, sharePackage);
                CrashlyticsWrapper.log("SharePanelListenerHelper", "onCancelClicked");
            }

            @Override // X.InterfaceC1084240eDD
            public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                r1.onChannelShare(channelKey, z, sharePackage, context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChannelShare channelKey ");
                sb.append(channelKey);
                CrashlyticsWrapper.log("SharePanelListenerHelper", StringBuilderCache.release(sb));
                C1085410eF6.LIZ = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0090 A[PHI: r2
              0x0090: PHI (r2v5 X.0e85) = (r2v3 X.0e85), (r2v7 X.0e85) binds: [B:19:0x008e, B:17:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
            @Override // X.InterfaceC1084240eDD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(java.lang.Long r14, X.C1069070dok r15, com.ss.android.ugc.aweme.sharer.ui.SharePackage r16, android.content.Context r17) {
                /*
                    Method dump skipped, instructions count: 241
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1084230eDC.LIZLLL(java.lang.Long, X.0dok, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.content.Context):void");
            }
        };
    }
}
