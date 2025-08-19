package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284241EMh extends C1EN1 {
    public final InterfaceC2284741EOf N;

    /* renamed from: O, reason: collision with root package name */
    public final long f4793O;
    public final C1ENN P;
    public int Q;
    public int R;

    @Override // X.C2284431ENa
    public final void el1() {
    }

    @Override // X.C2284431ENa
    public final boolean gl1() {
        C1ENN c1enn = this.P;
        bl1();
        c1enn.LIZ();
        return false;
    }

    @Override // X.C2284431ENa
    public final FeedDataKey al1() {
        if (TextUtils.isEmpty(this.F) && this.N.LIZLLL(this.f4793O) != null) {
            this.F = this.N.LIZLLL(this.f4793O).LJ();
        }
        if (TextUtils.isEmpty(this.F)) {
            this.F = "live_merge_null";
        }
        return FeedDataKey.LIZ(this.f4793O, this.F, cl1());
    }

    @Override // X.C2284431ENa
    public final String cl1() {
        if (StringUtils.isEmpty(this.C) && this.N.LIZLLL(this.f4793O) != null) {
            if (this.N.LIZLLL(this.f4793O).LJIILJJIL() != null) {
                return this.N.LIZLLL(this.f4793O).LJIILJJIL();
            }
            return "";
        }
        return this.C;
    }

    public final void jl1(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getPath());
            sb.append("?");
            sb.append(uri.getQuery());
            this.C = StringBuilderCache.release(sb);
        }
    }

    public C2284241EMh(IFeedRepository iFeedRepository, InterfaceC2284561ENn interfaceC2284561ENn, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC2284591ENq interfaceC2284591ENq, C1ENN c1enn, long j) {
        super(iFeedRepository, interfaceC2284561ENn, interfaceC2284591ENq);
        this.N = interfaceC2284741EOf;
        this.f4793O = j;
        this.P = c1enn;
    }
}
