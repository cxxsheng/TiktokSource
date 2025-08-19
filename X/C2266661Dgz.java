package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.1Dgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266661Dgz {
    public static String LIZJ(Bundle bundle) {
        if (bundle != null && bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") != null) {
            return bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA").getString("enter_from_merge");
        }
        return "";
    }

    public static String LIZLLL(Bundle bundle) {
        if (bundle == null || bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") == null) {
            return "";
        }
        return bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA").getString("enter_method", "");
    }

    public static boolean LIZIZ(C1161404Zl c1161404Zl, C04K2 c04k2, int i, int i2) {
        InterfaceC1161504Zm interfaceC1161504Zm = c1161404Zl.LJIIZILJ;
        if (interfaceC1161504Zm == null) {
            return LIZ(c1161404Zl, c04k2, i, i2, null);
        }
        if (!((C2266801DhD) interfaceC1161504Zm).LIZ(c1161404Zl.LJI())) {
            return LIZ(c1161404Zl, c04k2, i, i2, null);
        }
        return false;
    }

    public static boolean LIZ(C1161404Zl c1161404Zl, C04K2 c04k2, int i, int i2, RunnableC2266821DhF runnableC2266821DhF) {
        if (c1161404Zl.LJIIJJI == null) {
            return false;
        }
        InterfaceC282640Avj interfaceC282640AvjCreateLiveRoomFragment = ((ILiveAudienceSDKService) ServiceManager.getService(ILiveAudienceSDKService.class)).createLiveRoomFragment(c1161404Zl.LJI(), c1161404Zl.LJFF());
        c1161404Zl.LJIJJLI = interfaceC282640AvjCreateLiveRoomFragment;
        c1161404Zl.LJIJJ = interfaceC282640AvjCreateLiveRoomFragment.getRealAction().self();
        if (c04k2 != null) {
            c1161404Zl.LJIJJLI.getRealAction().nc(c04k2);
        }
        long jLJI = c1161404Zl.LJI();
        Bundle bundleLJFF = c1161404Zl.LJFF();
        Fragment fragment = c1161404Zl.LJIJJ;
        if (fragment.getArguments() != null) {
            if (bundleLJFF != null) {
                fragment.getArguments().putString("preview_stream_status", bundleLJFF.getString("preview_stream_status", GeckoXAdapter.INVALID_BUCKET_ID));
            }
            fragment.getArguments().putLong("live.intent.extra.ROOM_ID", jLJI);
            fragment.getArguments().putString("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TYPE", "click");
            long j = bundleLJFF.getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME", 0L);
            if (j > 0) {
                fragment.getArguments().putLong("live.intent.extra.EXTRA_ENTER_ROOM_STAR_TIME", j);
            }
            fragment.getArguments().putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", i2);
        }
        if (runnableC2266821DhF != null) {
            runnableC2266821DhF.run();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) c1161404Zl.LJIIJJI).getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(i, c1161404Zl.LJIJJ);
        fragmentTransactionBeginTransaction.commit();
        return true;
    }
}
