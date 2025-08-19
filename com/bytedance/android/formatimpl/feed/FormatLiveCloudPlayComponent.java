package com.bytedance.android.formatimpl.feed;

import X.C0LPT;
import X.InterfaceC1659530tB6;
import Y.AConsumerS100S0100000_13;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class FormatLiveCloudPlayComponent extends AbsFeedComponent {
    public static final /* synthetic */ int n = 0;
    public CompositeDisposable j;
    public C0LPT k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Aweme> f5366m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FormatLiveCloudPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.j = null;
        this.f5366m.clear();
        C0LPT c0lpt = this.k;
        if (c0lpt != null) {
            c0lpt.onDestroy();
        }
        this.k = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveCloudPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f5366m = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j = new CompositeDisposable();
        RxUtilKt.LIZIZ(LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.FALSE).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 22), 1)), this.j);
    }

    public final void LJLIL(List<? extends Aweme> list) {
        String aid;
        Unit unit;
        try {
            Aweme awemeLJL = LJL(list);
            if (awemeLJL != null && (aid = awemeLJL.getAid()) != null && aid.length() != 0) {
                C0LPT c0lpt = this.k;
                if (c0lpt != null && c0lpt.LIZIZ(aid)) {
                    return;
                }
                C0LPT c0lpt2 = this.k;
                if (c0lpt2 != null) {
                    c0lpt2.LIZJ(aid, LJJZ(awemeLJL));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.f.FormatLiveCloudPlayComponent", "handleNewDataInner", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJJZ(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            java.lang.String r13 = "optString(...)"
            java.lang.String r8 = "avatar_recmd_extra"
            java.lang.String r11 = "play_id"
            java.lang.String r12 = "1"
            java.lang.String r10 = "java/lang/Throwable"
            java.lang.String r9 = "getAddCacheParams"
            java.lang.String r7 = "c.b.a.for11.f.FormatLiveCloudPlayComponent"
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r5 = r15.avatarInfo
            java.lang.String r14 = ""
            if (r5 != 0) goto L1a
            r5 = r14
        L1a:
            java.lang.String r4 = r15.getAid()
            if (r4 != 0) goto L21
            r4 = r14
        L21:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L35
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = r0.optString(r11)     // Catch: java.lang.Throwable -> L35
            if (r3 != 0) goto L2d
            r3 = r14
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L33
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L33
            goto L41
        L33:
            r0 = move-exception
            goto L37
        L35:
            r0 = move-exception
            r3 = r14
        L37:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r9, r10, r12)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L41:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = r15.extraInfo     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L48
            r0 = r14
        L48:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = r1.optString(r8)     // Catch: java.lang.Throwable -> L69
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r13)     // Catch: java.lang.Throwable -> L69
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "avatar_room_id"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L6c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r13)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L66
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L66
            goto L7a
        L66:
            r0 = move-exception
            r14 = r1
            goto L6d
        L69:
            r0 = move-exception
            r1 = r14
            goto L6f
        L6c:
            r0 = move-exception
        L6d:
            r1 = r14
            r14 = r2
        L6f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r9, r10, r12)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            r2 = r14
        L7a:
            r6.put(r11, r3)
            java.lang.String r0 = "room_id"
            r6.put(r0, r1)
            java.lang.String r0 = "item_id"
            r6.put(r0, r4)
            java.lang.String r0 = "avatar_info"
            r6.put(r0, r5)
            r6.put(r8, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.formatimpl.feed.FormatLiveCloudPlayComponent.LJJZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.HashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.Aweme LJL(java.util.List r11) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "getCloudCardAweme"
            java.lang.String r4 = "c.b.a.for11.f.FormatLiveCloudPlayComponent"
            java.lang.String r10 = ""
            java.util.Iterator r9 = r11.iterator()
        Le:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r3 = r9.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            int r1 = r3.getAwemeType()
            r0 = 162(0xa2, float:2.27E-43)
            if (r1 != r0) goto Le
            int r1 = r3.isAvatarLive
            r0 = 1
            if (r1 != r0) goto Le
            r2 = 0
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r3.extraInfo     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L2f
            r0 = r10
        L2f:
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L4e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "avatar_recmd_extra"
            java.lang.String r0 = r8.optString(r0)     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L3d
            r0 = r10
        L3d:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "avatar_room_type"
            int r8 = r1.optInt(r0)     // Catch: java.lang.Throwable -> L4e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4c
            goto L5a
        L4c:
            r0 = move-exception
            goto L50
        L4e:
            r0 = move-exception
            r8 = 0
        L50:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L5a:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r3.avatarInfo     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L61
            r0 = r10
        L61:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "play_type"
            int r2 = r1.optInt(r0)     // Catch: java.lang.Throwable -> L70
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L70
            goto L7b
        L70:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L7b:
            com.bytedance.android.format.model.FormatLiveRoomType r0 = com.bytedance.android.format.model.FormatLiveRoomType.SINGLE
            int r0 = r0.getValue()
            if (r8 != r0) goto Le
            com.bytedance.android.format.model.FormatLiveRoom$PlayType r0 = com.bytedance.android.format.model.FormatLiveRoom.PlayType.V3
            int r0 = r0.getType()
            if (r2 != r0) goto Le
            return r3
        L8c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.formatimpl.feed.FormatLiveCloudPlayComponent.LJL(java.util.List):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FormatLiveCloudPlayComponent$handleRefreshResult$1(this, list, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FormatLiveCloudPlayComponent$handleLoadMore$1(this, list, null), 3, null);
    }
}
