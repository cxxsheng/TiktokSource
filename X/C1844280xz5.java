package X;

import Y.ACListenerS40S0100000_2;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844280xz5 {
    public final C1299570joW LIZ;
    public final InterfaceC1844290xz6 LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public final void LIZ(Set set) {
        if (set != null && !set.isEmpty() && set.size() > 1) {
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    IMContact contact = (IMContact) it.next();
                    CreateGroupShareUtil.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(contact, "contact");
                    if (CreateGroupShareUtil.LJI(contact)) {
                    }
                }
            }
            if (set.size() > 10) {
                if (!this.LIZLLL) {
                    LIZIZ(false, false);
                    return;
                }
                return;
            }
            if (!this.LIZIZ.LIZ(0)) {
                this.LIZ.LIZ.setVisibility(0);
            }
            CreateGroupShareUtil.LIZ.getClass();
            int iLJFF = CreateGroupShareUtil.LJFF(set);
            this.LIZJ = iLJFF;
            if (iLJFF == 2) {
                LIZIZ(false, false);
                return;
            }
            return;
        }
        if (!this.LIZIZ.LIZ(4)) {
            this.LIZ.LIZ.setVisibility(4);
        }
        LIZIZ(false, false);
    }

    public final boolean LIZIZ(boolean z, boolean z2) {
        int i;
        if (!z2) {
            if (this.LIZLLL != z) {
                if (z) {
                    CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
                    int i2 = this.LIZJ;
                    createGroupShareUtil.getClass();
                    if (CreateGroupShareUtil.LIZ(i2)) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        this.LIZLLL = z;
        C1299570joW c1299570joW = this.LIZ;
        ImageView imageView = c1299570joW.LIZIZ;
        if (z) {
            i = R.drawable.im_ic_share_create_group_selected;
        } else if (c1299570joW.LIZJ) {
            i = R.drawable.im_ic_share_create_group_unselected_gray;
        } else {
            i = R.drawable.im_ic_share_create_group_unselected;
        }
        imageView.setImageResource(i);
        this.LIZIZ.LIZIZ(z);
        if (z) {
            ViewGroup viewGroup = this.LIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114930));
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1112f5));
            C1435805cv.LIZJ(viewGroup, StringBuilderCache.release(sb));
            return true;
        }
        ViewGroup viewGroup2 = this.LIZ.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11455e));
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1112f5));
        C1435805cv.LIZJ(viewGroup2, StringBuilderCache.release(sb2));
        return true;
    }

    public C1844280xz5(C1299570joW createGroupPayload, InterfaceC1844290xz6 callback, boolean z) {
        Intrinsics.checkNotNullParameter(createGroupPayload, "createGroupPayload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = createGroupPayload;
        this.LIZIZ = callback;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(createGroupPayload.LIZ, new ACListenerS40S0100000_2(this, 2906));
        if (!callback.LIZ(4)) {
            createGroupPayload.LIZ.setVisibility(4);
        }
        LIZIZ(z, true);
    }
}
