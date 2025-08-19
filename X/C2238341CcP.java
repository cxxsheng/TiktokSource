package X;

import Y.AFunctionS479S0100000_48;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.ProfileVisitorApi;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.ProfileVisitorListApi;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorListParameters;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorListResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238341CcP extends C0G80<ProfileVisitorListResponse> {
    public final ProfileVisitorFirstListResponse a;
    public volatile long b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public long g;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    public final void LJIIJJI() {
        if (this.a.getHasMoreNew() && this.d == 0) {
            C2238351CcQ c2238351CcQ = new C2238351CcQ();
            c2238351CcQ.LIZJ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            c2238351CcQ.LIZIZ = this.f;
            c2238351CcQ.LIZ = this.g;
            ProfileVisitorListParameters profileVisitorListParameters = new ProfileVisitorListParameters(c2238351CcQ, null);
            long j = this.b;
            Lazy lazy = ProfileVisitorListApi.LIZ;
            Observable<R> map = ((ProfileVisitorApi) ProfileVisitorListApi.LIZ.getValue()).fetchNewProfileVisitorList(Long.valueOf(j), Integer.valueOf(profileVisitorListParameters.getCount()), Long.valueOf(profileVisitorListParameters.getUnreadCursor()), Integer.valueOf(profileVisitorListParameters.getFilterCount()), Integer.valueOf(profileVisitorListParameters.getAddressBookAccess())).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 245), 15));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            C0G0B.LIZIZ(this, C0G0B.LIZ(map));
            this.c = 0;
            return;
        }
        C2238351CcQ c2238351CcQ2 = new C2238351CcQ();
        c2238351CcQ2.LIZJ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        c2238351CcQ2.LIZ = this.g;
        ProfileVisitorListParameters profileVisitorListParameters2 = new ProfileVisitorListParameters(c2238351CcQ2, null);
        long j2 = this.b;
        Lazy lazy2 = ProfileVisitorListApi.LIZ;
        Observable<R> map2 = ((ProfileVisitorApi) ProfileVisitorListApi.LIZ.getValue()).fetchHistoryProfileVisitorList(Long.valueOf(j2), Integer.valueOf(profileVisitorListParameters2.getCount()), Long.valueOf(profileVisitorListParameters2.getUnreadCursor()), Integer.valueOf(profileVisitorListParameters2.getAddressBookAccess())).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 246), 15));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        C0G0B.LIZIZ(this, C0G0B.LIZ(map2));
        this.c = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2238341CcP(com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse r6) {
        /*
            r5 = this;
            java.lang.String r0 = "firstRequestData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            r5.a = r6
            boolean r0 = r6.getHasMoreNew()
            r1 = 0
            if (r0 == 0) goto L3c
            java.lang.Long r0 = r6.getNextCursorString()
            if (r0 == 0) goto L47
            long r3 = r0.longValue()
        L1c:
            r5.b = r3
            r0 = 1
            r5.e = r0
            java.lang.Integer r0 = r6.getFilterCountNew()
            if (r0 == 0) goto L3a
            int r0 = r0.intValue()
        L2b:
            r5.f = r0
            java.lang.Long r0 = r6.getUnreadCursor()
            if (r0 == 0) goto L37
            long r1 = r0.longValue()
        L37:
            r5.g = r1
            return
        L3a:
            r0 = 0
            goto L2b
        L3c:
            java.lang.Long r0 = r6.getNextCursorOld()
            if (r0 == 0) goto L47
            long r3 = r0.longValue()
            goto L1c
        L47:
            r3 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2238341CcP.<init>(com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse):void");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorListResponse, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(ProfileVisitorListResponse profileVisitorListResponse) {
        long jLongValue;
        int iIntValue;
        long jLongValue2;
        long jLongValue3;
        ProfileVisitorListResponse profileVisitorListResponse2 = profileVisitorListResponse;
        super.handleData(profileVisitorListResponse2);
        if (profileVisitorListResponse2 != 0) {
            Long nextCursor = profileVisitorListResponse2.getNextCursor();
            if (nextCursor != null) {
                jLongValue = nextCursor.longValue();
            } else {
                jLongValue = this.b;
            }
            this.b = jLongValue;
            Integer filterCount = profileVisitorListResponse2.getFilterCount();
            if (filterCount != null) {
                iIntValue = filterCount.intValue();
            } else {
                iIntValue = this.f;
            }
            this.f = iIntValue;
            Long unreadCursor = profileVisitorListResponse2.getUnreadCursor();
            if (unreadCursor != null) {
                jLongValue2 = unreadCursor.longValue();
            } else {
                jLongValue2 = this.g;
            }
            this.g = jLongValue2;
            profileVisitorListResponse2.setVisitorDataMap(C2032207qv.LIZ(profileVisitorListResponse2.getVisitorList(), profileVisitorListResponse2.getVisitorTimestamp()));
            this.mData = profileVisitorListResponse2;
            if (this.d == 0 && !Intrinsics.areEqual(profileVisitorListResponse2.getHasMore(), Boolean.TRUE)) {
                this.d = 1;
                if (this.a.getHasMoreOld()) {
                    Long nextCursorOld = this.a.getNextCursorOld();
                    if (nextCursorOld != null) {
                        jLongValue3 = nextCursorOld.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    this.b = jLongValue3;
                }
            }
            this.e = Intrinsics.areEqual(profileVisitorListResponse2.getHasMore(), Boolean.TRUE);
        }
    }
}
