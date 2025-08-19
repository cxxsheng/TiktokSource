package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.admin.presenter.AdminPresenter;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1804606vJ extends AbstractC1804706vK implements C07IR {
    public VHeadView a;
    public TextView b;
    public View c;
    public TextView d;
    public HSImageView e;
    public final Context f;
    public C1881607Il g;
    public final AdminPresenter h;
    public final String i;
    public final long j;

    @Override // X.C07IR
    public final void LLIIIL(C07IS c07is, Exception exc) {
    }

    public final Map<String, String> h2() {
        HashMap map = new HashMap();
        map.put("anchor_id", String.valueOf(this.i));
        map.put("room_id", String.valueOf(this.j));
        map.put("to_user_id", String.valueOf(this.g.LIZ.getIdStr()));
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1804706vK
    public final <T> void LJJJI(T t2) {
        ImageModel newImIconWithLevel;
        if (t2 instanceof C1881607Il) {
            C1881607Il c1881607Il = (C1881607Il) t2;
            this.g = c1881607Il;
            User user = c1881607Il.LIZ;
            if (user == null) {
                return;
            }
            if (this.a != null) {
                if (user.getAvatarThumb() != null) {
                    ImageUtil.LJIIL(this.a, user.getAvatarThumb());
                } else {
                    this.a.setImageResource(R.drawable.__res_0x7f086941);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS41S0100000_3(user, 441));
            }
            this.d.setText(user.getNickName());
            if (user.getUserHonor() != null && (newImIconWithLevel = user.getUserHonor().getNewImIconWithLevel()) != null && !CollectionUtils.isEmpty(newImIconWithLevel.getUrls())) {
                LiveImageUtils.LJIILIIL(this.e, newImIconWithLevel, new ImageLoadListenerAdapter() { // from class: X.04do
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                        ViewGroup.LayoutParams layoutParams = this.LIZ.e.getLayoutParams();
                        int iLIZJ = C1621630sBy.LIZJ(32.0f);
                        layoutParams.width = iLIZJ;
                        layoutParams.height = (i2 * iLIZJ) / i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.e, layoutParams);
                    }
                });
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
    }

    @Override // X.C07IR
    public final void a1(boolean z, Exception exc) {
        if (!z) {
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            ExceptionUtils.handleException(this.f, exc);
        }
    }

    @Override // X.C07IR
    public final void LLFF(User user, boolean z) {
        if (!z) {
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            RxBus.LIZJ().LIZ(new C1804906vM(z, user.getIdStr()));
            if (!LiveFlavorUtils.isDouyin) {
                ToastUtil.centerToast(R.string.__res_0x7f11a3dc);
            }
        }
    }

    public C1804606vJ(Context context, View view, String str, long j) {
        super(view);
        this.a = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klw);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2m);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30i_res_0x7f0ac28b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS41S0100000_3(this, 442));
        this.f = context;
        this.i = str;
        this.j = j;
        this.h = new AdminPresenter(this);
    }
}
