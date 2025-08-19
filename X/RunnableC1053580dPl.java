package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0dPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1053580dPl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ C1047690dGG b;

    public RunnableC1053580dPl(FragmentActivity fragmentActivity, C1047690dGG c1047690dGG) {
        this.a = fragmentActivity;
        this.b = c1047690dGG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ALog.d("cfzh", "async-preload begin...");
        Context context = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1053680dPv.LIZ;
        C1053590dPm c1053590dPm = (C1053590dPm) concurrentHashMap.get(context);
        if (c1053590dPm == null) {
            c1053590dPm = new C1053590dPm(context);
            concurrentHashMap.put(context, c1053590dPm);
        }
        C1047690dGG c1047690dGG = this.b;
        CommentColorMode commentColorMode = c1047690dGG.g;
        if (!c1047690dGG.f) {
            c1053590dPm.LIZ(R.drawable.__res_0x7f082a7f, R.color.TextSecondary, commentColorMode);
        } else {
            c1053590dPm.LIZ(R.drawable.__res_0x7f082b6d, R.color.TextSecondary, commentColorMode);
        }
        C1047690dGG c1047690dGG2 = this.b;
        if (!c1047690dGG2.f) {
            CommentColorMode commentColorMode2 = c1047690dGG2.g;
            c1053590dPm.LIZ(R.drawable.__res_0x7f082b14, R.color.__res_0x7f06028c, commentColorMode2);
            c1053590dPm.LIZ(R.drawable.__res_0x7f082c46, R.color.__res_0x7f06028c, commentColorMode2);
            c1053590dPm.LIZ(R.drawable.__res_0x7f082c29, R.color.__res_0x7f06028c, commentColorMode2);
            c1053590dPm.LIZ(R.drawable.__res_0x7f082e51, R.color.__res_0x7f06028c, commentColorMode2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async-preload end, cache is ");
        sb.append(c1053590dPm.LIZJ);
        sb.append(", ");
        sb.append(((ConcurrentHashMap) c1053590dPm.LIZLLL).size());
        ALog.d("cfzh", StringBuilderCache.release(sb));
    }
}
