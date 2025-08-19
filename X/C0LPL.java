package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LPL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPL extends ViewModel implements InterfaceC2137908Ja {
    public static final /* synthetic */ int d = 0;
    public String a = "";
    public String b = "";
    public boolean c;

    public final void Yk1(String str) {
        if (this.a.length() > 0 && !Intrinsics.areEqual(str, this.a)) {
            this.b = "";
        }
        this.a = str;
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        String aid;
        String aid2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPageViewModel onAwemeChange ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (aweme == null || (aid2 = aweme.getAid()) == null) {
            aid2 = "";
        }
        Yk1(aid2);
    }
}
