package com.bytedance.android.live.liveinteract.voicechat.dialog;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TalkOnlineGuestClickOptionDialog extends CommonBottomDialog {
    public final Function1<Option, Unit> callback;
    public final Boolean showChangePosition;
    public final Boolean showInviteFriends;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39d9;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Option {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Option[] $VALUES;
        public static final Option CHANGE_POSITION;
        public static final Option INVITE_FRIENDS;

        public static EnumEntries<Option> getEntries() {
            return $ENTRIES;
        }

        public static Option[] values() {
            return (Option[]) $VALUES.clone();
        }

        static {
            Option option = new Option("CHANGE_POSITION", 0);
            CHANGE_POSITION = option;
            Option option2 = new Option("INVITE_FRIENDS", 1);
            INVITE_FRIENDS = option2;
            Option[] optionArr = {option, option2};
            $VALUES = optionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(optionArr);
        }

        public static Option valueOf(String str) {
            return (Option) Enum.valueOf(Option.class, str);
        }

        public Option(String str, int i) {
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        View viewFindViewById2;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Boolean bool = this.showChangePosition;
        if (bool != null && !bool.booleanValue() && (viewFindViewById2 = findViewById(R.id._1v__res_0x7f0ab544)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        Boolean bool2 = this.showInviteFriends;
        if (bool2 != null && !bool2.booleanValue() && (viewFindViewById = findViewById(R.id._2h__res_0x7f0ab958)) != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById3 = findViewById(R.id._1v__res_0x7f0ab544);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 419));
        }
        View viewFindViewById4 = findViewById(R.id._2h__res_0x7f0ab958);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 420));
        }
        View viewFindViewById5 = findViewById(R.id.tv_cancel);
        if (viewFindViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS40S0100000_2(this, 421));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TalkOnlineGuestClickOptionDialog(Context context, Boolean bool, Boolean bool2, Function1<? super Option, Unit> callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.showChangePosition = bool;
        this.showInviteFriends = bool2;
        this.callback = callback;
    }
}
