package X;

import X.C1740710vI2;
import X.C1863720yUR;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863720yUR extends AbstractC1861480yQp {
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3840m;
    public final Function1<Boolean, Unit> n;
    public final Function1<Context, Unit> o;
    public final Function1<String, Unit> p;

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        return new C1857710yKk(this.a, this.b, this.l, AppImageUri.parse(R.drawable.im_ic_interactive_notice_enterprise_change), new ContentState(this.f3840m, CollectionsKt__CollectionsKt.emptyList()), null, new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0), new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.b2c.manager.EnterPriseAccountSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                Activity activity;
                View itemView = view;
                num.intValue();
                int iIntValue = num2.intValue();
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view2, "<unused var>");
                Intrinsics.checkNotNullParameter(map, "<unused var>");
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 5) {
                            C1863720yUR c1863720yUR = this.this$0;
                            Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
                            Function1<Boolean, Unit> function1 = c1863720yUR.n;
                            if (function1 != null) {
                                function1.invoke(Boolean.FALSE);
                            }
                        }
                    } else {
                        Function1<Context, Unit> function12 = this.this$0.o;
                        if (function12 != null) {
                            Context context = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            function12.invoke(context);
                        }
                    }
                } else {
                    IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(R.drawable.__res_0x7f08095d, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11230c), true, new ALambdaS561S0200000_36(this.this$0, itemView, 82));
                    Context context2 = itemView.getContext();
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                        IMInternalProxy.get().getSessionLongClickPopoverService().LIZLLL(activity);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        Function1<String, Unit> function1 = this.p;
        if (function1 != null) {
            function1.invoke(mobContext.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session cell show ");
        sb.append(this.a);
        IMLog.i(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1863720yUR(String title, String content, Function1 function1, Function1 function12, Function1 function13) {
        super("general_enterprise_change", 56, 0L, 99990, 4);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.l = title;
        this.f3840m = content;
        this.n = function1;
        this.o = function12;
        this.p = function13;
    }
}
