package com.bytedance.android.live.ktv.common.ordersong.feedback;

import X.AbstractC19783912Ly;
import X.C0C58;
import X.C269880Ab9;
import X.C309490Bxw;
import X.C651350PZy;
import X.InterfaceC269870Ab8;
import X.InterfaceC651360PZz;
import Y.AConsumerS94S0100000_6;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.FeedbackApi;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class KtvMusicFeedbackViewModel {
    public final IRoom LIZ;
    public final boolean LIZIZ;
    public final CompositeDisposable LIZJ;
    public final NextLiveData<List<IssueCategory>> LIZLLL;
    public final NextLiveData<Boolean> LJ;

    public KtvMusicFeedbackViewModel() {
        IRoom room = C309490Bxw.LIZJ();
        boolean zLJ = C309490Bxw.LJ();
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = zLJ;
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new NextLiveData<>();
        this.LJ = new NextLiveData<>();
    }

    public final void LIZIZ(int i, String thirdPartyScene) {
        Intrinsics.checkNotNullParameter(thirdPartyScene, "thirdPartyScene");
        Observable observableSubscribeOn = FeedbackApi.CC.getFeedbackType$default((FeedbackApi) LiveClient.get().getService(FeedbackApi.class), this.LIZ.getId(), this.LIZ.getId(), i, thirdPartyScene, null, 16, null).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 35), 26), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(21), 26)), this.LIZJ);
    }

    public final void LIZ(int i, final String requestPage, final String thirdPartyScene, final String musicName, final String singer, final String categories, final String contents) throws JSONException {
        String str;
        List<String> arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(thirdPartyScene, "thirdPartyScene");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(singer, "singer");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(contents, "contents");
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        JSONObject jSONObject = new JSONObject();
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        jSONObject.put("link_mode", linkMode);
        if (linkMode != 0) {
            if (linkMode != 2) {
                if (linkMode != 8) {
                    if (linkMode != 32) {
                        str = "other";
                    } else {
                        str = "video_talk";
                    }
                } else {
                    str = "audio_talk";
                }
            } else {
                str = "video_audience";
            }
        } else {
            str = "none";
        }
        jSONObject.put("link_type", str);
        jSONObject.put("music_name", musicName);
        jSONObject.put("singer_name", singer);
        if (this.LIZIZ) {
            if (c0c58LJIIL.LJIJJ == 1) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_client_mixstream", z);
        }
        InterfaceC269870Ab8 interfaceC269870Ab8 = C269880Ab9.LIZ;
        if (interfaceC269870Ab8 == null || (arrayList = interfaceC269870Ab8.LJI()) == null) {
            arrayList = new ArrayList<>();
        }
        jSONObject.put("recent_song_info", arrayList);
        jSONObject.put("link_mic_str", c0c58LJIIL.LJFF);
        Observable<AbstractC19783912Ly> observableSubscribeOn = ((FeedbackApi) LiveClient.get().getService(FeedbackApi.class)).feedback(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", Long.valueOf(this.LIZ.getId())), TuplesKt.to("channel_id", Long.valueOf(this.LIZ.getId())), TuplesKt.to("issue_category", categories), TuplesKt.to("issue_content", contents), TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(i)), TuplesKt.to("third_party_scene", thirdPartyScene), TuplesKt.to("vendor", Integer.valueOf(Config.Vendor.BYTE.getValue())), TuplesKt.to("anchor_id", this.LIZ.getOwnerUserIdString()), TuplesKt.to("self_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)))).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackViewModel$feedback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19783912Ly abstractC19783912Ly) {
                this.this$0.LJ.setValue(Boolean.TRUE);
                ToastUtil.centerToast(R.string.__res_0x7f119e3f);
                KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.this$0;
                String str2 = thirdPartyScene;
                ktvMusicFeedbackViewModel.getClass();
                if (Intrinsics.areEqual("ksong_song_info", str2)) {
                    String requestPage2 = requestPage;
                    String songName = musicName;
                    String singerName = singer;
                    String feedback = categories;
                    Intrinsics.checkNotNullParameter(requestPage2, "requestPage");
                    Intrinsics.checkNotNullParameter(songName, "songName");
                    Intrinsics.checkNotNullParameter(singerName, "singerName");
                    Intrinsics.checkNotNullParameter(feedback, "feedback");
                    InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
                    if (interfaceC651360PZz != null) {
                        interfaceC651360PZz.LIZLLL(requestPage2, songName, singerName, feedback);
                    }
                } else {
                    String str3 = categories;
                    String content = contents;
                    KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel2 = this.this$0;
                    String str4 = thirdPartyScene;
                    ktvMusicFeedbackViewModel2.getClass();
                    boolean zAreEqual = Intrinsics.areEqual("ksong", str4);
                    Intrinsics.checkNotNullParameter(content, "content");
                    InterfaceC651360PZz interfaceC651360PZz2 = C651350PZy.LIZ;
                    if (interfaceC651360PZz2 != null) {
                        interfaceC651360PZz2.LIZIZ(str3, content, zAreEqual);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 26), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 34), 26));
    }
}
