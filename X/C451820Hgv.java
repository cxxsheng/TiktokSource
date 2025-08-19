package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.pull.PullScene;

/* renamed from: X.0Hgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C451820Hgv {
    public static void LIZ(int i, PullScene pullScene) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setBadgeNumberFromHost]badgeNumber:");
        sb.append(i);
        sb.append(" scene:");
        sb.append(pullScene.sceneStr);
        C450470Hek.LIZJ("PullService", StringBuilderCache.release(sb));
    }
}
