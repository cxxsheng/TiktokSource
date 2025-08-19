package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1IsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2401141IsP {
    void adRePlay(Context context, Aweme aweme);

    void changePageBreak(Context context, Aweme aweme, Aweme aweme2, String str, long j, int i);

    void destroyBreak(Context context, Aweme aweme, String str, long j, int i);

    void handleVideoEventAvailable(Context context, Aweme aweme);

    void onPlayCompleted(Context context, Aweme aweme, long j, int i);

    void play(Context context, Aweme aweme, int i);

    void rePlay(Context context, Aweme aweme, int i);
}
