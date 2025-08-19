package Y;

import X.AbstractC1665450tKe;
import X.C16EO;
import X.C215181192y;
import X.InterfaceC1670480tSl;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.DouPlusNewToastResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.ArrayList;
import kotlin.Unit;

/* loaded from: classes28.dex */
public class AContinuationS678S0100000_33 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public AContinuationS678S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS678S0100000_33 aContinuationS678S0100000_33, Task task) {
        String str;
        Aweme aweme;
        if (task != null) {
            str = (String) task.getResult();
        } else {
            str = null;
        }
        if (AwemeRawAdExtensions.LJIIZILJ(str) && (aweme = ((C215181192y) aContinuationS678S0100000_33.l0).LJ) != null) {
            aweme.hasSubmitAdFeedback = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS678S0100000_33 aContinuationS678S0100000_33, Task task) {
        if (!task.isFaulted() && !task.isCancelled()) {
            InterfaceC1670480tSl interfaceC1670480tSl = (InterfaceC1670480tSl) aContinuationS678S0100000_33.l0;
            if (interfaceC1670480tSl != null) {
                interfaceC1670480tSl.LIZ((DouPlusNewToastResponse) task.getResult());
                return Unit.INSTANCE;
            }
            return null;
        }
        InterfaceC1670480tSl interfaceC1670480tSl2 = (InterfaceC1670480tSl) aContinuationS678S0100000_33.l0;
        if (interfaceC1670480tSl2 != null) {
            interfaceC1670480tSl2.onFail();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$1(AContinuationS678S0100000_33 aContinuationS678S0100000_33, Task task) {
        OftenWatchInfoViewHolder oftenWatchInfoViewHolder = (OftenWatchInfoViewHolder) aContinuationS678S0100000_33.l0;
        int i = OftenWatchInfoViewHolder.s;
        oftenWatchInfoViewHolder.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", oftenWatchInfoViewHolder.h.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(oftenWatchInfoViewHolder.o));
        eventMapBuilderNewBuilder.appendParam("enter_method", oftenWatchInfoViewHolder.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder", "com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder", "mobCardShow", "()V", "0");
        return null;
    }

    public static final Object then$2(AContinuationS678S0100000_33 aContinuationS678S0100000_33, Task task) {
        FeedInteractStickerManager feedInteractStickerManager = (FeedInteractStickerManager) aContinuationS678S0100000_33.l0;
        ArrayList<InteractStickerStruct> arrayList = (ArrayList) task.getResult();
        if (feedInteractStickerManager.LJIILIIL != null) {
            feedInteractStickerManager.LJIIIZ(arrayList);
        } else if (!CollectionUtils.isEmpty(arrayList)) {
            AbstractC1665450tKe abstractC1665450tKeLLJJJIL = feedInteractStickerManager.LIZ.LLJJJIL();
            feedInteractStickerManager.LJIILIIL = abstractC1665450tKeLLJJJIL;
            if (abstractC1665450tKeLLJJJIL != null) {
                abstractC1665450tKeLLJJJIL.LJJIIZI(feedInteractStickerManager.LIZIZ);
            }
            AbstractC1665450tKe abstractC1665450tKe = feedInteractStickerManager.LJIILIIL;
            if (abstractC1665450tKe != null) {
                abstractC1665450tKe.LJJI();
            }
            feedInteractStickerManager.LIZIZ();
            feedInteractStickerManager.LJIIIZ(arrayList);
        }
        return Unit.INSTANCE;
    }
}
