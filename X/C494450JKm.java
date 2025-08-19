package X;

import android.os.BaseBundle;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494450JKm {
    public static void LIZ(final int i, final String str, final String str2, final FollowAwemeCallback followAwemeCallback) {
        final AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class);
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0JKo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeMainIpcProvider awemeMainIpcProvider2 = awemeMainIpcProvider;
                int i2 = i;
                String str3 = str;
                String str4 = str2;
                final FollowAwemeCallback followAwemeCallback2 = followAwemeCallback;
                awemeMainIpcProvider2.awemeFollow(i2, str3, str4, new IpcBaseCallback() { // from class: X.0JKp
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public final void onResponse(int i3, String str5, Object obj) {
                        FollowAwemeCallback followAwemeCallback3 = followAwemeCallback2;
                        BaseBundle baseBundle = (BaseBundle) obj;
                        if (i3 == 100) {
                            if (followAwemeCallback3 != null && baseBundle != null) {
                                followAwemeCallback3.onFollowAwemeResult(Boolean.valueOf(baseBundle.getBoolean("followAwemeState")));
                                return;
                            }
                            return;
                        }
                        if (i3 == 103) {
                            if (followAwemeCallback3 == null || baseBundle == null) {
                                return;
                            }
                            followAwemeCallback3.onFailure(baseBundle.getInt("followAwemeCode"), baseBundle.getString("followAwemeMSG"));
                            return;
                        }
                        followAwemeCallback3.onFailure(-1, "ipc fail");
                    }
                });
            }
        });
    }
}
