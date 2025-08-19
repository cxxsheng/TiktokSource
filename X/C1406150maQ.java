package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.experiment.ColorRingSupportDraft;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentStoryMixExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0maQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406150maQ {
    public List<C1760210vnU> LIZ = new ArrayList();
    public final List<C1760210vnU> LIZIZ = new ArrayList();
    public final Keva LIZJ;

    public static boolean LIZJ() {
        return ((Boolean) ColorRingSupportDraft.LIZ.getValue()).booleanValue();
    }

    public final List<C1760210vnU> LIZIZ() {
        if (!LIZJ()) {
            return new ArrayList();
        }
        if (((Boolean) MomentStoryMixExp.LIZ.getValue()).booleanValue()) {
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C1406150maQ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new_moment_color_ring_draft");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LIZJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onMomentDraftDeleteEvent(C1404410mXc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZJ()) {
            return;
        }
        LIZ(event.LIZ.getPublishId());
    }

    public final void LIZ(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (!LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteDraft itemId: ");
        sb.append(itemId);
        StringBuilderCache.release(sb);
        List<C1760210vnU> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((C1760210vnU) obj).LIZ, itemId)) {
                arrayList.add(obj);
            }
        }
        this.LIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.LIZJ.erase(itemId);
    }
}
