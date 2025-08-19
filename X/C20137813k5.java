package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.poi.LifeFeedMerchantInfo;
import com.ss.android.ugc.aweme.feed.model.poi.LifeSpuCardStruct;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.follow.card.api.FollowPoiCardUnsubscribeApi;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.PoiDcardStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.13k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20137813k5 extends DCardVHDelegate {
    public PopupToast LJIIIZ;

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final void LIZIZ() {
        super.LIZIZ();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final C1011590cK2 LIZJ() {
        return new C1011590cK2() { // from class: X.108c
            {
                super(this.LIZIZ);
            }

            @Override // X.C1011590cK2
            public void onJsEvent(Js2NativeEvent event) throws Throwable {
                String strOptString;
                Aweme aweme;
                final LifeSpuCardStruct lifeSpuCard;
                String string;
                Long userId;
                Intrinsics.checkNotNullParameter(event, "event");
                XReadableMap params = event.getParams();
                if (params != null) {
                    strOptString = XCollectionsKt.optString(params, "subEvent", "");
                } else {
                    strOptString = null;
                }
                if (Intrinsics.areEqual(strOptString, "follow_poi_card_selected_event")) {
                    String strLIZ = C0WTO.LIZ();
                    Keva keva = C0WTO.LIZ;
                    if (keva.getAll().containsKey(strLIZ)) {
                        keva.storeInt(strLIZ, keva.getInt(strLIZ, 0) + 1);
                    } else {
                        keva.storeInt(strLIZ, 1);
                    }
                    String strLIZ2 = C0WTO.LIZ();
                    for (String str : keva.getAll().keySet()) {
                        if (!Intrinsics.areEqual(str, strLIZ2)) {
                            Intrinsics.checkNotNull(str);
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SERVER, false, 2, (Object) null)) {
                                C0WTO.LIZ.erase(str);
                            }
                        }
                    }
                    XReadableMap params2 = event.getParams();
                    if (params2 != null) {
                        C0WTO.LIZ.storeInt("card_last_index", XCollectionsKt.optInt(params2, "position", 0));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(strOptString, "goods_card_unsubscribe_confirm") && (aweme = this.LIZIZ.LJ) != null && (lifeSpuCard = aweme.getLifeSpuCard()) != null) {
                    final C20137813k5 c20137813k5 = this.LIZIZ;
                    FollowPoiCardUnsubscribeApi.LIZ.getClass();
                    FollowPoiCardUnsubscribeApi followPoiCardUnsubscribeApiLIZ = C412210FzE.LIZ();
                    LifeFeedMerchantInfo merchantUserInfo = lifeSpuCard.getMerchantUserInfo();
                    if (merchantUserInfo == null || (userId = merchantUserInfo.getUserId()) == null || (string = userId.toString()) == null) {
                        string = "";
                    }
                    followPoiCardUnsubscribeApiLIZ.unSubscribeProductUser(string, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.108a
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            DmtToast.makeNeutralToast(c20137813k5.LIZ.LIZ.getContext(), R.string.__res_0x7f116891).show();
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(BaseResponse baseResponse) {
                            String string2;
                            Long userId2;
                            Long userId3;
                            BaseResponse t2 = baseResponse;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            if (t2.status_code == 0) {
                                PopupToast popupToast = c20137813k5.LJIIIZ;
                                if (popupToast != null) {
                                    popupToast.showToast(0, 0, 17, 3000);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("life_follow_spu_card_setting");
                                sb.append(AccountProxyService.userService().getCurUserId());
                                Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
                                LifeFeedMerchantInfo merchantUserInfo2 = lifeSpuCard.getMerchantUserInfo();
                                String string3 = null;
                                if (merchantUserInfo2 != null && (userId3 = merchantUserInfo2.getUserId()) != null) {
                                    string2 = userId3.toString();
                                } else {
                                    string2 = null;
                                }
                                repo.storeInt(string2, 1);
                                LifeFeedMerchantInfo merchantUserInfo3 = lifeSpuCard.getMerchantUserInfo();
                                if (merchantUserInfo3 != null && (userId2 = merchantUserInfo3.getUserId()) != null) {
                                    string3 = userId2.toString();
                                }
                                EventBusWrapper.post(new C192382108b(string3, 1));
                            }
                        }
                    });
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final void LJII() {
        super.LJII();
        C167H.LJFF("");
    }

    @Subscribe
    public final void longPressDislike(C20137913k6 event) {
        String aid;
        DCard dCard;
        Intrinsics.checkNotNullParameter(event, "event");
        DCard dCard2 = this.LIZLLL;
        if (dCard2 != null && dCard2.LIZLLL) {
            Aweme aweme = event.LIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.LJ;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2) && (dCard = this.LIZLLL) != null) {
                dCard.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventType", "onDislike")));
            }
        }
    }

    @Subscribe
    public final void longPressUnsubscribe(C20138013k7 event) {
        String aid;
        DCard dCard;
        Intrinsics.checkNotNullParameter(event, "event");
        DCard dCard2 = this.LIZLLL;
        if (dCard2 != null && dCard2.LIZLLL) {
            Aweme aweme = event.LIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.LJ;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2) && (dCard = this.LIZLLL) != null) {
                dCard.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventType", "onUnsubscribe")));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final String LIZLLL(Aweme aweme) {
        String musicUrl;
        VideoUrlModel playAddr;
        VideoUrlModel playAddr2;
        String urlKey;
        VideoUrlModel playAddr3;
        List<String> urlList;
        VideoUrlModel playAddr4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LifeSpuCardStruct lifeSpuCard = aweme.getLifeSpuCard();
        if (lifeSpuCard == null || (musicUrl = lifeSpuCard.getMusicUrl()) == null) {
            musicUrl = "";
        }
        Video video = aweme.getVideo();
        String[] strArr = null;
        if (video != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        if (C13S7.LJIIIIZZ(playAddr)) {
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                playAddr2 = video2.getPlayAddr();
            } else {
                playAddr2 = null;
            }
            Video video3 = aweme.getVideo();
            if (video3 != null && (playAddr4 = video3.getPlayAddr()) != null) {
                urlKey = playAddr4.getUrlKey();
            } else {
                urlKey = null;
            }
            Video video4 = aweme.getVideo();
            if (video4 != null && (playAddr3 = video4.getPlayAddr()) != null && (urlList = playAddr3.getUrlList()) != null) {
                strArr = (String[]) urlList.toArray(new String[0]);
            }
            String strLJIIJ = C13U1.LIZ().LJIIJ(C20055213Sh.LJIIJJI(playAddr2), urlKey, strArr);
            if (strLJIIJ == null) {
                return "";
            }
            return strLJIIJ;
        }
        return musicUrl;
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final void LJIIIIZZ(int i) {
        VideoUrlModel playAddr;
        String str;
        super.LJIIIIZZ(i);
        Aweme aweme = this.LJ;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            String strLIZLLL = LIZLLL(aweme);
            if (aweme.getVideo() == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    playAddr = video.getPlayAddr();
                } else {
                    playAddr = null;
                }
                if (C13S7.LJIIIIZZ(playAddr)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("播放音频有预加载！！");
                    sb.append(strLIZLLL);
                    StringBuilderCache.release(sb);
                    str = ProfileManager.VERSION;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("播放音频没有预加载！！");
                    sb2.append(strLIZLLL);
                    StringBuilderCache.release(sb2);
                    str = "0";
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("success", str);
            eventMapBuilderNewBuilder.appendParam("aweme_type", Integer.valueOf(aweme.getAwemeType()).toString());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_event_follow_card_music_preload", mapBuilder);
        }
        this.LIZIZ.LJJLL(true);
    }

    @Subscribe
    public final void onShareComplete(ShareCompleteEvent event) {
        String conversationId;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        DCard dCard = this.LIZLLL;
        if (dCard != null && dCard.LIZLLL) {
            IMContact iMContact = event.contact;
            String uid = null;
            if (iMContact instanceof IMUser) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                str = "private";
                conversationId = null;
                uid = ((IMUser) iMContact).getUid();
            } else if (iMContact instanceof IMConversation) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                conversationId = ((IMConversation) iMContact).getConversationId();
                str = "group";
            } else {
                conversationId = null;
                str = null;
            }
            DCard dCard2 = this.LIZLLL;
            if (dCard2 != null) {
                dCard2.LIZLLL(MapsKt__MapsKt.mapOf(TuplesKt.to("eventType", "onShare"), TuplesKt.to("toUserId", uid), TuplesKt.to("conversationId", conversationId), TuplesKt.to("chatType", str)));
            }
        }
    }

    @Subscribe
    public final void deleteAweme(C192382108b event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        DCard dCard = this.LIZLLL;
        int iIntValue = 0;
        if (dCard != null && dCard.LIZLLL) {
            if (event.LIZ != null) {
                this.LIZ.LIZLLL.feedDataContext().LJIIJ(event.LIZ, "none");
            }
            if (event.LIZIZ != null) {
                this.LIZ.LIZLLL.feedDataContext().LJIILIIL(event.LIZIZ, "none");
            }
            if (event.LIZ == null && event.LIZIZ == null) {
                C2127808Fd c2127808Fd = new C2127808Fd();
                HashSet<String> hashSet = new HashSet<>();
                for (Aweme aweme : this.LIZ.LIZLLL.feedDataContext().v3()) {
                    if (aweme.isLifeSpuCard() && aweme.getAid() != null) {
                        hashSet.add(aweme.getAid());
                    }
                }
                c2127808Fd.LIZ.LJFF = hashSet;
                Integer num = this.LJFF;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                c2127808Fd.LIZ.LIZJ = iIntValue;
                Aweme aweme2 = this.LJ;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                DeleteParams deleteParams = c2127808Fd.LIZ;
                deleteParams.LIZLLL = aid;
                deleteParams.LIZ = 1;
                deleteParams.LIZIZ = 4;
                DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.LIZLLL.feedDataContext();
                Intrinsics.checkNotNull(deleteParamsLIZ);
                iFeedDataContextFeedDataContext.LIZ(deleteParamsLIZ, "none");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20137813k5(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        super(params, viewHolder, aweme, poiDCardStruct);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
    public final void LJ(Activity activity, Aweme aweme, PoiDcardStruct poiDCardStruct, VideoViewHolderProducerParams params, int i) {
        String nickName;
        LifeFeedMerchantInfo merchantUserInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJ(activity, aweme, poiDCardStruct, params, i);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d29a3, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubh);
        LifeSpuCardStruct lifeSpuCard = aweme.getLifeSpuCard();
        if (lifeSpuCard == null || (merchantUserInfo = lifeSpuCard.getMerchantUserInfo()) == null || (nickName = merchantUserInfo.getNickName()) == null) {
            nickName = "";
        }
        textView.setText(nickName);
        this.LJIIIZ = new PopupToast(activity, viewInflate);
    }
}
