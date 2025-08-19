package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0klT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336120klT<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ PropDetailFeedPanel a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public C1336120klT(PropDetailFeedPanel propDetailFeedPanel, boolean z, String str) {
        this.a = propDetailFeedPanel;
        this.b = z;
        this.c = str;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        if (!task.isFaulted() && !task.isCancelled()) {
            C0GU1 c0gu1 = (C0GU1) task.getResult();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.c);
            final boolean z = this.b;
            final PropDetailFeedPanel propDetailFeedPanel = this.a;
            c0gu1.LJIIIZ(new IModFavoriteList() { // from class: X.0klS
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    PropDetailFeedPanel propDetailFeedPanel2 = propDetailFeedPanel;
                    if (!z) {
                        propDetailFeedPanel2.L();
                    } else {
                        propDetailFeedPanel2.M();
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<String> effectIds) {
                    String str;
                    Intrinsics.checkNotNullParameter(effectIds, "effectIds");
                    NewFaceStickerBean newFaceStickerBeanO = propDetailFeedPanel.O();
                    if (newFaceStickerBeanO != null) {
                        newFaceStickerBeanO.isFavorite = z;
                    }
                    PropDetailFeedPanel propDetailFeedPanel2 = propDetailFeedPanel;
                    boolean z2 = z;
                    NewFaceStickerBean newFaceStickerBeanO2 = propDetailFeedPanel2.O();
                    if (newFaceStickerBeanO2 != null) {
                        EventBus.getDefault().post(new C1332060kev(newFaceStickerBeanO2));
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("type", "sticker");
                        if (z2) {
                            str = "collect";
                        } else {
                            str = "uncollect";
                        }
                        pairArr[1] = TuplesKt.to("action", str);
                        pairArr[2] = TuplesKt.to("id", newFaceStickerBeanO2.id);
                        CommonUtilsKt.LJI("trends_info_action_event", CommonUtilsKt.LJIIZILJ(pairArr));
                    }
                }
            }, "default", listListOf, z);
            return null;
        }
        PropDetailFeedPanel propDetailFeedPanel2 = this.a;
        if (!this.b) {
            propDetailFeedPanel2.L();
            return null;
        }
        propDetailFeedPanel2.M();
        return null;
    }
}
