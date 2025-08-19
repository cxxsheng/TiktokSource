package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog;

import X.C0B5K;
import X.C0C7H;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C286290B3w;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS19S0200000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvInteractGroupDialog extends CommonBottomDialog {
    public static final String ANCHOR_BG_URL = "https://p6.douyinpic.com/aweme-client-static-resource/ttlive_bg_anchor_group.png~tplv-obj.image";
    public static final C0B5K Companion = new Object() { // from class: X.0B5K
    };
    public static final String EVENT_NAME = "livesdk_group_chat_invite_toast";
    public static final String INVITE_CREATE = "create";
    public static final String INVITE_JOIN = "join";
    public static final String ON_CLICK = "click";
    public static final String ON_SHOW = "show";
    public final String mBodyText;
    public final String mConversationID;
    public final String mConversationShortID;
    public final Context mCtx;
    public final CompositeDisposable mDisposable;
    public final String mHeaderText;
    public final List<IImageModel> mImageModels;
    public final boolean mIsAnchor;
    public final String source;
    public int source_type;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d8f;
    }

    public final int getSource_type() {
        return this.source_type;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDisposable.dispose();
    }

    public final void setSource_type(int i) {
        this.source_type = i;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IImageModel iImageModel;
        IImageModel iImageModel2;
        InterfaceC1162204Zt<IRoom> room;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ((TextView) findViewById(R.id._0lj_res_0x7f0aad37)).setText(this.mHeaderText);
        ((TextView) findViewById(R.id._0lg_res_0x7f0aad34)).setText(this.mBodyText);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        IRoom value = null;
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show KtvInteractGroupDialog: ");
        sb.append(currentScene);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append("KtvInteractGroupDialog");
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (this.mIsAnchor) {
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alp), true);
            IImageModel iImageModelGenBy = IImageModel.CC.genBy("https://p6.douyinpic.com/aweme-client-static-resource/ttlive_bg_anchor_group.png~tplv-obj.image");
            TransmitHandler transmitHandler = ImageLoader.LIZ;
            new C286290B3w(iImageModelGenBy).LIZ((HSImageView) findViewById(R.id.alp));
            makeLog("create", "show");
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alo), false);
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.kag), false);
            ((TextView) findViewById(R.id.b_0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2bf));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b_0), new ACListenerS17S0200000_3(value, this, 45));
        } else {
            makeLog("join", "show");
            HSImageView hSImageView = (HSImageView) findViewById(R.id.alo);
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, true);
            List<IImageModel> list = this.mImageModels;
            if (list != null && (iImageModel2 = list.get(0)) != null) {
                ImageLoader.LJFF(hSImageView, iImageModel2);
            }
            HSImageView hSImageView2 = (HSImageView) findViewById(R.id.kag);
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView2, true);
            List<IImageModel> list2 = this.mImageModels;
            if (list2 != null && (iImageModel = list2.get(1)) != null) {
                ImageLoader.LJFF(hSImageView2, iImageModel);
            }
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alp), false);
            ((TextView) findViewById(R.id.b_0)).setText("加歌友群");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b_0), new ACListenerS19S0200000_6(value, this, 47));
        }
        this.mDisposable.add(Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 608), 353)));
    }

    public final void makeLog(String str, String str2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String str3;
        String str4;
        String str5;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            if (value.isLiveTypeAudio()) {
                str3 = "voice_live";
            } else {
                str3 = "video_live";
            }
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            if (currentScene != 9) {
                str4 = "party";
                if (currentScene != 12 && !LinkMicPlayMode.isEqualOnVoice(value)) {
                    str4 = "radio";
                }
            } else {
                str4 = "ktv";
            }
            String ownerUserIdString = value.getOwnerUserIdString();
            String strValueOf = String.valueOf(value.getId());
            if (this.mIsAnchor) {
                str5 = "anchor";
            } else if (C0C7H.LJIIJ().LJIIL()) {
                str5 = "guest";
            } else {
                str5 = "user";
            }
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("live_type", str3);
            pairArr[1] = TuplesKt.to("function_type", str4);
            pairArr[2] = TuplesKt.to("anchor_id", ownerUserIdString);
            pairArr[3] = TuplesKt.to("room_id", strValueOf);
            pairArr[4] = TuplesKt.to("user_type", str5);
            pairArr[5] = TuplesKt.to("invite_type", str);
            pairArr[6] = TuplesKt.to("action_type", str2);
            String str6 = this.source;
            if (str6 == null) {
                str6 = "";
            }
            pairArr[7] = TuplesKt.to("invite_source", str6);
            MiddlewareLiveLogger.inst().sendLog("livesdk_group_chat_invite_toast", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public KtvInteractGroupDialog(Context mCtx, boolean z, String mHeaderText, String mBodyText, List<? extends IImageModel> list, String mConversationID, String mConversationShortID, String str) {
        super(mCtx);
        Intrinsics.checkNotNullParameter(mCtx, "mCtx");
        Intrinsics.checkNotNullParameter(mHeaderText, "mHeaderText");
        Intrinsics.checkNotNullParameter(mBodyText, "mBodyText");
        Intrinsics.checkNotNullParameter(mConversationID, "mConversationID");
        Intrinsics.checkNotNullParameter(mConversationShortID, "mConversationShortID");
        this.mCtx = mCtx;
        this.mIsAnchor = z;
        this.mHeaderText = mHeaderText;
        this.mBodyText = mBodyText;
        this.mImageModels = list;
        this.mConversationID = mConversationID;
        this.mConversationShortID = mConversationShortID;
        this.source = str;
        this.mDisposable = new CompositeDisposable();
        this.source_type = 23;
    }
}
