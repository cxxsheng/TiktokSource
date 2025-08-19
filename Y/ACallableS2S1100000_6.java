package Y;

import X.C271440Adf;
import X.C271670Ae2;
import X.C273940Ahh;
import X.C274930AjI;
import X.C274940AjJ;
import android.content.SharedPreferences;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACallableS2S1100000_6 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS2S1100000_6 aCallableS2S1100000_6) {
        return TuplesKt.to((AVMusic) aCallableS2S1100000_6.l1, aCallableS2S1100000_6.s0);
    }

    public static final Object call$2(ACallableS2S1100000_6 aCallableS2S1100000_6) {
        SharedPreferences.Editor editorEdit = ((SharedPreferences) aCallableS2S1100000_6.l1).edit();
        String str = aCallableS2S1100000_6.s0;
        str.toString();
        editorEdit.putString("annie_setting_from_server_key", str);
        return Boolean.valueOf(editorEdit.commit());
    }

    public static final Object call$0(ACallableS2S1100000_6 aCallableS2S1100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aCallableS2S1100000_6.l1;
        String str = aCallableS2S1100000_6.s0;
        LiveInnerFeedHelper liveInnerFeedHelper = c271440Adf.H1;
        C274940AjJ listener = c271440Adf.T1;
        liveInnerFeedHelper.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!liveInnerFeedHelper.LJI) {
            liveInnerFeedHelper.LJI = true;
            IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper.LIZLLL();
            if (iHostCheckLiveLIZLLL != null) {
                iHostCheckLiveLIZLLL.l0("inner_feed", listener);
            }
        }
        LiveInnerFeedHelper liveInnerFeedHelper2 = c271440Adf.H1;
        List<Room> list = c271440Adf.C;
        liveInnerFeedHelper2.getClass();
        c271440Adf.H1.LJFF(LiveInnerFeedHelper.LIZ(str, list), c271440Adf.V1);
        return null;
    }

    public static final Object call$3(ACallableS2S1100000_6 aCallableS2S1100000_6) {
        C273940Ahh c273940Ahh = (C273940Ahh) aCallableS2S1100000_6.l1;
        C271670Ae2 c271670Ae2 = c273940Ahh.c;
        if (c271670Ae2 != null) {
            String str = aCallableS2S1100000_6.s0;
            LiveInnerFeedHelper liveInnerFeedHelper = c271670Ae2.LJIL;
            C274930AjI listener = c273940Ahh.g;
            liveInnerFeedHelper.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!liveInnerFeedHelper.LJI) {
                liveInnerFeedHelper.LJI = true;
                IHostCheckLive iHostCheckLiveLIZLLL = liveInnerFeedHelper.LIZLLL();
                if (iHostCheckLiveLIZLLL != null) {
                    iHostCheckLiveLIZLLL.l0("inner_feed", listener);
                }
            }
            LiveInnerFeedHelper liveInnerFeedHelper2 = c271670Ae2.LJIL;
            List<? extends Room> list = c271670Ae2.LJJIIJZLJL;
            liveInnerFeedHelper2.getClass();
            c271670Ae2.LJIL.LJFF(LiveInnerFeedHelper.LIZ(str, list), c273940Ahh.h);
        }
        return Unit.INSTANCE;
    }

    public ACallableS2S1100000_6(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
