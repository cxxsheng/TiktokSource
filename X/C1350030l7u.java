package X;

import Y.ACListenerS58S0100000_21;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeExperienceFixAB;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350030l7u extends ListenAwemeBasePresenter implements InterfaceC20201713uO {
    public DuxImageView i;
    public DuxTextView j;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
        ArrayList<InterfaceC20201713uO> arrayList = ListenAwemeAlarm.LJFF;
        if (arrayList.contains(this)) {
            arrayList.remove(this);
        }
    }

    public final String d0() {
        if (ListenAwemePlayerUISimplityOptExperiment.LIZIZ()) {
            String string = getQContext().context().getString(R.string.__res_0x7f115100);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getQContext().context().getString(R.string.__res_0x7f1150fe);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1350030l7u(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
    }

    public static String e0(int i) {
        if (i == 0) {
            return "00";
        }
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    @Override // X.InterfaceC20201713uO
    public final void LIZ(boolean z) {
        C1400400mR9 c1400400mR9Y;
        if (z) {
            ListenAwemeNewPlayer listenAwemeNewPlayerX = X();
            if (listenAwemeNewPlayerX != null) {
                listenAwemeNewPlayerX.LJIJJLI = true;
                return;
            }
            return;
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = X();
        if (listenAwemeNewPlayerX2 != null) {
            listenAwemeNewPlayerX2.LJIIIZ("ListenAwemeAlarmPresenter");
        }
        if (!((Boolean) ListenAwemeExperienceFixAB.LIZ.getValue()).booleanValue() || (c1400400mR9Y = Y()) == null) {
            return;
        }
        c1400400mR9Y.d = false;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void a0(RefreshParam refreshParam) {
        if (refreshParam != null && refreshParam.e > 0 && refreshParam != null) {
            long j = refreshParam.e;
            ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
            if (j >= System.currentTimeMillis()) {
                ListenAwemeAlarm.LIZLLL = j;
                long jCurrentTimeMillis = j - System.currentTimeMillis();
                ((Handler) ListenAwemeAlarm.LJIIIZ.getValue()).postDelayed((Runnable) ListenAwemeAlarm.LJIIJ.getValue(), jCurrentTimeMillis);
                ListenAwemeAlarm.LJII(jCurrentTimeMillis);
            }
            refreshParam.e = 0L;
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        this.i = (DuxImageView) getQuery().find(R.id.n3x).viewNullable();
        this.j = (DuxTextView) getQuery().find(R.id.n3y).viewNullable();
        View view = getView();
        if (view != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(d0());
            sb.append("按钮");
            view.setContentDescription(StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS58S0100000_21(this, 61));
        ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
        ArrayList<InterfaceC20201713uO> arrayList = ListenAwemeAlarm.LJFF;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
    }

    @Override // X.InterfaceC20201713uO
    public final void B(int i, int i2) {
        String strRelease;
        String strD0;
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            if (i == 0 && i2 == 0) {
                strD0 = d0();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(e0(i));
                sb.append(':');
                sb.append(e0(i2));
                strD0 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(strD0, "format(...)");
            }
            duxTextView.setText(strD0);
        }
        View view = getView();
        if (view != null) {
            if (i == 0 && i2 == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(d0());
                sb2.append("按钮");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getQContext().context().getString(R.string.__res_0x7f115116, Integer.valueOf(i), Integer.valueOf(i2)));
                sb3.append("按钮");
                strRelease = StringBuilderCache.release(sb3);
            }
            view.setContentDescription(strRelease);
        }
        DuxImageView duxImageView = this.i;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f082b62);
        }
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
    }
}
