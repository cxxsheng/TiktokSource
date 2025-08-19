package com.bytedance.android.livesdk.interactivity.api;

import X.C1442240nWd;
import X.C1442740nXR;
import X.C920250Zwi;
import X.C920310Zwo;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialogV2;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class RoomIntroService implements IRoomIntroService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomIntroService
    public String getRoomIntroDialogTag() {
        return "com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomIntroService
    public void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
        if (C1442740nXR.LIZ.getValue().LIZ()) {
            RoomIntroDialogV2.Companion companion = RoomIntroDialogV2.Companion;
            C920310Zwo c920310Zwo = new C920310Zwo(room, liveMode, l, c1442240nWd, function1, function12);
            companion.getClass();
            RoomIntroDialogV2.Companion.LIZ(fragmentActivity, c920310Zwo);
            return;
        }
        RoomIntroDialog.Companion companion2 = RoomIntroDialog.Companion;
        Intrinsics.checkNotNull(fragmentActivity);
        C920250Zwi c920250Zwi = new C920250Zwi(room, liveMode, l);
        companion2.getClass();
        RoomIntroDialog.Companion.LIZ(fragmentActivity, c920250Zwi);
    }
}
