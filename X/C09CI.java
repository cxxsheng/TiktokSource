package X;

import X.AnonymousClass0905;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S2101000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* renamed from: X.09CI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CI {
    public static long LIZ;

    public static final void LIZ(boolean z, InterfaceC1659530tB6 context, final String method) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        final Aweme currentItem = context.feedDataContext().getCurrentItem();
        final String enterFrom = context.getFeedParamP().getEnterFrom();
        final int i = !context.feedPlayerContext().LJIJJLI(currentItem) ? 1 : 0;
        if (z) {
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt((System.currentTimeMillis() - LIZ) / 1000);
            AnonymousClass0904.LIZ("hotzone_dismiss", new Function1<AnonymousClass0905, Unit>() { // from class: com.ss.android.ugc.aweme.detail.jingxuan.JXPadMobHelperKt$mobHotZoneDismiss$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AnonymousClass0905 anonymousClass0905) throws JSONException {
                    String aid;
                    String uid;
                    Integer num;
                    User author;
                    AnonymousClass0905 mob = anonymousClass0905;
                    Intrinsics.checkNotNullParameter(mob, "$this$mob");
                    mob.LIZIZ("enter_from", enterFrom);
                    Aweme aweme = currentItem;
                    Object objValueOf = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    mob.LIZIZ("group_id", aid);
                    Aweme aweme2 = currentItem;
                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    mob.LIZIZ("author_id", uid);
                    mob.LIZIZ("exit_method", method);
                    Aweme aweme3 = currentItem;
                    if (aweme3 != null && (num = aweme3.duration) != null) {
                        objValueOf = Integer.valueOf(num.intValue() / 1000);
                    }
                    mob.LIZ(objValueOf, "item_duration");
                    mob.LIZ(Integer.valueOf(iRoundToInt), "duration");
                    mob.LIZ(Integer.valueOf(PadCommonServiceImpl.LIZJ().isInPadLandscapeMode() ? 1 : 0), "is_pad_landscape");
                    mob.LIZ(Integer.valueOf(i), "is_pause");
                    return Unit.INSTANCE;
                }
            });
        } else {
            LIZ = System.currentTimeMillis();
            AnonymousClass0904.LIZ("hotzone_show", new ALambdaS3S2101000_4(enterFrom, currentItem, method, i, 2));
        }
    }
}
