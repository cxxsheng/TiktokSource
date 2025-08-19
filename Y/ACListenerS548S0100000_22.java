package Y;

import X.C1451910nmE;
import X.C1480900oWz;
import X.C21588019Tv;
import X.C919460ZvR;
import X.C919700Zvp;
import X.C956740atZ;
import X.InterfaceC919800Zvz;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes16.dex */
public class ACListenerS548S0100000_22 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS548S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        ((C956740atZ) aCListenerS548S0100000_22.l0).LIZ("cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((ChapterRecommendListDialogFragment) aCListenerS548S0100000_22.l0).useRecommendChapterDirectly();
    }

    public static final void onClick$0(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        C1451910nmE c1451910nmE = (C1451910nmE) aCListenerS548S0100000_22.l0;
        ((C1480900oWz) c1451910nmE.d).LJIJJ();
        ((C1480900oWz) c1451910nmE.d).LJIJI();
    }

    public static final void onClick$2(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        EndLogHelper.markRoomErrorAsync(4, (C919700Zvp) aCListenerS548S0100000_22.l0);
        IEnterRoomController iEnterRoomController = ((C919700Zvp) aCListenerS548S0100000_22.l0).b.LJIIZILJ;
        if (iEnterRoomController != null) {
            iEnterRoomController.finishRoomAbnormal();
        }
        ((C919700Zvp) aCListenerS548S0100000_22.l0).b.LJ.LJIJI.setValue("click");
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        EndLogHelper.markRoomErrorAsync(5, (C919700Zvp) aCListenerS548S0100000_22.l0);
        dialogInterface.dismiss();
        InterfaceC919800Zvz taskGraphV2 = ((C919700Zvp) aCListenerS548S0100000_22.l0).getTaskGraphV2();
        if (taskGraphV2 != null) {
            RoomError roomError = new RoomError(208);
            roomError.LIZIZ = 208;
            roomError.LIZJ = "user cancel";
            roomError.LJ = EndReason.ENTER_FAILED.INSTANCE;
            taskGraphV2.LIZ(C919460ZvR.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_error", roomError), TuplesKt.to("key_enter_failed_source", "sourceQuitDialogCancel")));
        }
    }

    public static final void onClick$4(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        String eventType;
        String aid;
        ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).deleteAllChapters();
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).videoItemParams;
        String authorUid = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).aweme;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        c21588019Tv.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_chapter_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobDeleteChapterConfirm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static final void onClick$5(ACListenerS548S0100000_22 aCListenerS548S0100000_22, DialogInterface dialogInterface, int i) {
        String eventType;
        String aid;
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).videoItemParams;
        String authorUid = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((ChapterListDialogFragment) aCListenerS548S0100000_22.l0).aweme;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        c21588019Tv.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_chapter_confirm_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobDeleteChapterConfirmCancel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
