package X;

import X.C1740710vI2;
import X.C1863730yUS;
import X.InterfaceC1449305f6;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863730yUS extends AbstractC1861480yQp {
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3841m;
    public final Function1<Boolean, Unit> n;
    public final Function1<Context, Unit> o;
    public final Function0<Unit> p;

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        int i;
        String str = this.a;
        int i2 = this.b;
        String str2 = this.l;
        if (!TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f08093b;
        } else {
            i = R.drawable.__res_0x7f08093c;
        }
        return new C1857710yKk(str, i2, str2, AppImageUri.parse(i), new ContentState(this.f3841m, CollectionsKt__CollectionsKt.emptyList()), null, new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0), new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.notification.migration.GeneralNoticeMigrationInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                View itemView = view;
                num.intValue();
                int iIntValue = num2.intValue();
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view2, "<unused var>");
                Intrinsics.checkNotNullParameter(map, "<unused var>");
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 5) {
                            C1863730yUS c1863730yUS = this.this$0;
                            Context context = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c1863730yUS.LJIJJLI(context, false);
                        }
                    } else {
                        Function1<Context, Unit> function1 = this.this$0.o;
                        if (function1 != null) {
                            Context context2 = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            function1.invoke(context2);
                        }
                    }
                } else {
                    IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(R.drawable.__res_0x7f08095d, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11230c), true, new ALambdaS561S0200000_36(this.this$0, itemView, 161));
                    InterfaceC1449305f6 sessionLongClickPopoverService = IMInternalProxy.get().getSessionLongClickPopoverService();
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    sessionLongClickPopoverService.LIZLLL(topActivity);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session cell show ");
        sb.append(this.a);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public final void LJIJJLI(Context context, boolean z) {
        ALambdaS147S0110000_36 aLambdaS147S0110000_36 = new ALambdaS147S0110000_36(this, z, 21);
        if (z) {
            IImConversationService conversationService = IMInternalProxy.get().getConversationService();
            AhaUtil.Companion.getClass();
            conversationService.LJIJI(context, 7, C817760Vvn.LJFF(R.string.__res_0x7f110b7f), null, aLambdaS147S0110000_36);
            return;
        }
        aLambdaS147S0110000_36.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1863730yUS(String id, String title, String content, Function1 function1, Function0 function0, Function1 function12) {
        super(id, 52, 0L, 99989, 4);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.l = title;
        this.f3841m = content;
        this.n = function1;
        this.o = function12;
        this.p = function0;
    }
}
