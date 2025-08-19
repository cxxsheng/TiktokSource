package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.live.IMLiveApi;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveHintManager;
import com.ss.android.ugc.aweme.im.sdk.live.model.SongGroupLiveResponse;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ySF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1862360ySF implements Runnable {
    public static final RunnableC1862360ySF a = new RunnableC1862360ySF();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            if (!IMSongGroupLiveHintManager.LJ && !TextUtils.isEmpty(null)) {
                IMSongGroupLiveHintManager iMSongGroupLiveHintManager = IMSongGroupLiveHintManager.LIZ;
                Intrinsics.checkNotNull(null);
                Intrinsics.checkNotNullParameter(null, "groupId");
                System.currentTimeMillis();
                Keva keva = C1754050vdY.LJ().LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_live_song_float_bar_prefix_");
                sb.append((String) null);
                keva.getLong(StringBuilderCache.release(sb), 0L);
                if (1 == 0) {
                    Intrinsics.checkNotNull(null);
                    if (!TextUtils.isEmpty(null)) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(null);
                        if (conversationLJII != null && IMSongGroupLiveHintManager.LIZJ(conversationLJII)) {
                            IMLiveApi iMLiveApi = C1862380ySH.LIZ;
                            Intrinsics.checkNotNullParameter(null, "groupIds");
                            C1862380ySH.LIZ.getSongGroupLiveInfo(null, 2);
                            throw null;
                        }
                        IMSongGroupLiveHintManager.LJ = true;
                        boolean z = true & true;
                        iMSongGroupLiveHintManager.LIZIZ(new SongGroupLiveResponse(null));
                        return;
                    }
                    return;
                }
            }
            Iterator<String> it = IMSongGroupLiveHintManager.LJI;
            StringBuilder sb2 = new StringBuilder();
            if (it != null) {
                int i = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = next;
                    if (!TextUtils.equals(str, null)) {
                        sb2.append(str);
                        i++;
                        if (i >= 20) {
                            break;
                        } else {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() > 0) {
                IMSongGroupLiveHintManager iMSongGroupLiveHintManager2 = IMSongGroupLiveHintManager.LIZ;
                if (!TextUtils.isEmpty(string)) {
                    IMLiveApi iMLiveApi2 = C1862380ySH.LIZ;
                    C1862380ySH.LIZ.getSongGroupLiveInfo(string, 1).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new Observer<SongGroupLiveResponse>() { // from class: X.0ySG
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(SongGroupLiveResponse songGroupLiveResponse) {
                            SongGroupLiveResponse response = songGroupLiveResponse;
                            Intrinsics.checkNotNullParameter(response, "response");
                            IMSongGroupLiveHintManager.LIZ.LIZIZ(response);
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            IMSongGroupLiveHintManager iMSongGroupLiveHintManager3 = IMSongGroupLiveHintManager.LIZ;
                            IMSongGroupLiveHintManager.LJ();
                            IMSongGroupLiveHintManager.LIZ(600000L);
                        }
                    });
                    return;
                }
                return;
            }
            IMSongGroupLiveHintManager iMSongGroupLiveHintManager3 = IMSongGroupLiveHintManager.LIZ;
            if (!((Map) IMSongGroupLiveHintManager.LJII.getValue()).isEmpty()) {
                IMSongGroupLiveHintManager.LIZLLL();
                return;
            } else {
                IMSongGroupLiveHintManager.LIZ(600000L);
                return;
            }
        }
        IMSongGroupLiveHintManager iMSongGroupLiveHintManager4 = IMSongGroupLiveHintManager.LIZ;
        IMSongGroupLiveHintManager.LIZ(PageSessionHandleDelay.DEFAULT);
    }
}
