package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.UUID;

/* renamed from: X.0LHN, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LHN extends C0LHV {
    public C544140LFp LIZ;
    public String LIZIZ;
    public C544810LIe LIZJ;
    public C544890LIm LIZLLL;
    public C0LHX LJ;
    public String LJFF;
    public long LJI;
    public String LJII;
    public final String LJIIIIZZ = UUID.randomUUID().toString();

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public final int getType() {
        return 5;
    }

    public C0LHN(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public final void toBundle(Bundle bundle) {
        int iType;
        super.toBundle(bundle);
        bundle.putInt("_aweme_share_contact_params_type", 5);
        bundle.putBundle("_aweme_share_contact_params_extra", this.extras);
        bundle.putString("_aweme_share_contact_caller_local_entry", this.callerLocalEntry);
        bundle.putString("_aweme_open_sdk_share_contact_client_key", this.LIZIZ);
        C544810LIe c544810LIe = this.LIZJ;
        if (c544810LIe != null) {
            bundle.putSerializable("_aweme_open_sdk_share_contact_html_key", GsonUtil.toJson(c544810LIe));
        }
        bundle.putString("_aweme_open_sdk_share_contact_state_key", this.LJFF);
        C544140LFp c544140LFp = this.LIZ;
        Bundle bundle2 = new Bundle();
        C0LFS c0lfs = c544140LFp.LIZ;
        if (c0lfs != null) {
            c0lfs.serialize(bundle2);
            C0LFS c0lfs2 = c544140LFp.LIZ;
            if (c0lfs2 == null) {
                iType = 0;
            } else {
                iType = c0lfs2.type();
            }
            bundle2.putInt("_aweme_open_sdk_params_media_content_type", iType);
            bundle2.putInt("_aweme_open_sdk_params_media_content_version", 2);
        }
        bundle.putAll(bundle2);
        C544890LIm c544890LIm = this.LIZLLL;
        if (c544890LIm != null) {
            bundle.putSerializable("_aweme_open_sdk_share_contact_invite_card_key", GsonUtil.toJson(c544890LIm));
        }
        C0LHX c0lhx = this.LJ;
        if (c0lhx != null) {
            bundle.putSerializable("_aweme_open_sdk_share_contact_join_group_key", GsonUtil.toJson(c0lhx));
        }
        bundle.putLong("_aweme_open_sdk_params_sdk_launch_time", this.LJI);
    }

    @Override // X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public final void fromBundle(Bundle bundle) {
        C544810LIe c544810LIe;
        C544890LIm c544890LIm;
        super.fromBundle(bundle);
        this.callerVersion = bundle.getString("_aweme_params_caller_open_sdk_common_version");
        this.callerPackage = bundle.getString("_aweme_share_contact_caller_package");
        this.extras = bundle.getBundle("_aweme_share_contact_params_extra");
        this.callerLocalEntry = bundle.getString("_aweme_share_contact_caller_local_entry");
        this.LIZIZ = bundle.getString("_aweme_open_sdk_share_contact_client_key");
        String string = bundle.getString("_aweme_open_sdk_share_contact_html_key", "");
        C0LHX c0lhx = null;
        if (string != null) {
            try {
                c544810LIe = (C544810LIe) GsonUtil.fromJson(string, C544810LIe.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.mo.con114", "uns", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            c544810LIe = null;
        }
        this.LIZJ = c544810LIe;
        this.LIZ = C0LFW.LIZ(bundle);
        String string2 = bundle.getString("_aweme_open_sdk_share_contact_invite_card_key", "");
        if (string2 != null) {
            try {
                c544890LIm = (C544890LIm) GsonUtil.fromJson(string2, C544890LIm.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.mo.inv9", "uns", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("InviteCardObject", "", e2);
            }
        } else {
            c544890LIm = null;
        }
        this.LIZLLL = c544890LIm;
        try {
            c0lhx = (C0LHX) GsonUtil.fromJson(bundle.getString("_aweme_open_sdk_share_contact_join_group_key", ""), C0LHX.class);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.mo.joi", "uns", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("JoinGroupObject", String.valueOf(e3));
        }
        this.LJ = c0lhx;
        this.LJFF = bundle.getString("_aweme_open_sdk_share_contact_state_key", "");
        this.LJI = bundle.getLong("_aweme_open_sdk_params_sdk_launch_time");
    }
}
