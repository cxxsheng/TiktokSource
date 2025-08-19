package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.C05F3;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C2496209jZ;
import X.C309360Bxj;
import X.C314150CDa;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CPositionBeSetDialog extends LiveDialogFragment {
    public boolean isAnchor;
    public ILinkerMessageBridge linkerMsg;
    public long roomId;
    public static final C314150CDa Companion = new Object() { // from class: X.0CDa
    };
    public static final String VIDEO_ICON_URL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_c_position_be_invite.png";
    public static final String AUDIO_ICON_URL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_c_position_audio_be_invite.png";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable compositeDisposable = new CompositeDisposable();
    public int mTimeDown = 10;
    public RoomType mRoomType = RoomType.Video;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomType[] $VALUES;
        public static final RoomType Audio;
        public static final RoomType Video;

        public static EnumEntries<RoomType> getEntries() {
            return $ENTRIES;
        }

        public static RoomType[] values() {
            return (RoomType[]) $VALUES.clone();
        }

        static {
            RoomType roomType = new RoomType("Video", 0);
            Video = roomType;
            RoomType roomType2 = new RoomType("Audio", 1);
            Audio = roomType2;
            RoomType[] roomTypeArr = {roomType, roomType2};
            $VALUES = roomTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomTypeArr);
        }

        public static RoomType valueOf(String str) {
            return (RoomType) Enum.valueOf(RoomType.class, str);
        }

        public RoomType(String str, int i) {
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.dispose();
        _$_clearFindViewByIdCache();
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0CCz
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C2496209jZ linkerEnlargeUpdateContent;
        C2496209jZ linkerEnlargeUpdateContent2;
        C2496209jZ linkerEnlargeUpdateContent3;
        C2496209jZ linkerEnlargeUpdateContent4;
        C2496209jZ linkerEnlargeUpdateContent5;
        String ownerUserIdString;
        String strUserId;
        IRoom value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ILinkerMessageBridge iLinkerMessageBridge = this.linkerMsg;
        IImageModel iImageModel = null;
        if (iLinkerMessageBridge != null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            C2496209jZ linkerEnlargeUpdateContent6 = iLinkerMessageBridge.getLinkerEnlargeUpdateContent();
            if (linkerEnlargeUpdateContent6 != null) {
                strUserId = UserIdCompat.Companion.userId(linkerEnlargeUpdateContent6.c, linkerEnlargeUpdateContent6.d);
            } else {
                strUserId = null;
            }
            if (!Intrinsics.areEqual(ownerUserIdString, strUserId)) {
                ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f11b09b);
            } else {
                ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f11b09c);
            }
        }
        boolean z = false;
        if (this.mRoomType == RoomType.Video) {
            ((ImageView) _$_findCachedViewById(R.id.k17)).setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.k17)).setVisibility(0);
            ILinkerMessageBridge iLinkerMessageBridge2 = this.linkerMsg;
            if (iLinkerMessageBridge2 != null && (linkerEnlargeUpdateContent4 = iLinkerMessageBridge2.getLinkerEnlargeUpdateContent()) != null && linkerEnlargeUpdateContent4.e != null) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.k17);
                ILinkerMessageBridge iLinkerMessageBridge3 = this.linkerMsg;
                if (iLinkerMessageBridge3 != null && (linkerEnlargeUpdateContent5 = iLinkerMessageBridge3.getLinkerEnlargeUpdateContent()) != null) {
                    iImageModel = linkerEnlargeUpdateContent5.e;
                }
                ImageUtil.LJFF(imageView, iImageModel, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
            } else {
                ((SimpleDraweeView) _$_findCachedViewById(R.id.k17)).setImageURI(AUDIO_ICON_URL);
            }
        } else {
            ((ImageView) _$_findCachedViewById(R.id.kzd)).setVisibility(0);
            ILinkerMessageBridge iLinkerMessageBridge4 = this.linkerMsg;
            if (iLinkerMessageBridge4 != null && (linkerEnlargeUpdateContent = iLinkerMessageBridge4.getLinkerEnlargeUpdateContent()) != null && linkerEnlargeUpdateContent.e != null) {
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.kzd);
                ILinkerMessageBridge iLinkerMessageBridge5 = this.linkerMsg;
                if (iLinkerMessageBridge5 != null && (linkerEnlargeUpdateContent2 = iLinkerMessageBridge5.getLinkerEnlargeUpdateContent()) != null) {
                    iImageModel = linkerEnlargeUpdateContent2.e;
                }
                ImageUtil.LJFF(imageView2, iImageModel, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
            } else {
                ((SimpleDraweeView) _$_findCachedViewById(R.id.kzd)).setImageURI(AUDIO_ICON_URL);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_b), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 387)));
        ((TextView) _$_findCachedViewById(R.id.ewn)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b09a, Integer.valueOf(this.mTimeDown)));
        this.compositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 388), 15)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 389), 183)));
        ILinkerMessageBridge iLinkerMessageBridge6 = this.linkerMsg;
        if (iLinkerMessageBridge6 != null && (linkerEnlargeUpdateContent3 = iLinkerMessageBridge6.getLinkerEnlargeUpdateContent()) != null) {
            Integer num = linkerEnlargeUpdateContent3.f;
            int iOrdinal = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal();
            if (num != null && num.intValue() == iOrdinal) {
                z = true;
            }
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJJJJJ(z);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3948, viewGroup);
    }
}
