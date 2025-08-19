package X;

import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.common.RoomManageButton;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.StringLimitUtilsKt;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.07Ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1882007Ip extends C0XF0<C1881607Il, C1881707Im> {
    public final LiveRoomAdminManageListPresenter b;

    public abstract void LJII(C1881607Il c1881607Il, C1881707Im c1881707Im);

    public AbstractC1882007Ip(LiveRoomAdminManageListPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.b = presenter;
    }

    @Override // X.C0XF0
    public final void LJI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = this.b;
        liveRoomAdminManageListPresenter.LJFF.clear();
        liveRoomAdminManageListPresenter.LJII = false;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4339, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1881707Im(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1881607Il c1881607Il) {
        String string;
        C07HW c07hw;
        C296130BcO c296130BcO;
        IImageModel iImageModel;
        C17X2 c17x2Vw0;
        UserHonor userHonor;
        ImageModel newImIconWithLevel;
        final C1881707Im holder = (C1881707Im) viewHolder;
        C1881607Il item = c1881607Il;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        User user = item.LIZ;
        String str = "";
        final C17X1 c17x1 = null;
        if (user == null) {
            holder.h.setHandleListener(null);
            holder.c.setImageResource(R.drawable.__res_0x7f086941);
            holder.d.setText("");
            UtilityKotlinExtentionsKt.LJIJI(holder.i);
        } else {
            if (user.getAvatarThumb() != null) {
                ImageUtil.LJIILIIL(holder.c, user.getAvatarThumb(), -1, -1, -1, new ImageLoadListenerAdapter() { // from class: X.07Iq
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                        holder.c.setImageResource(R.drawable.__res_0x7f086941);
                    }
                });
            } else {
                holder.c.setImageResource(R.drawable.__res_0x7f086941);
            }
            String nickName = user.getNickName();
            if (nickName != null) {
                str = nickName;
            }
            holder.d.setText(StringLimitUtilsKt.ellipsis(str, 7));
            if (user.getUserHonor() != null && (userHonor = user.getUserHonor()) != null && (newImIconWithLevel = userHonor.getNewImIconWithLevel()) != null && !CollectionUtils.isEmpty(newImIconWithLevel.getUrls())) {
                LiveImageUtils.LJIILIIL(holder.e, newImIconWithLevel, new ImageLoadListenerAdapter() { // from class: X.04df
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                        ViewGroup.LayoutParams layoutParams = holder.e.getLayoutParams();
                        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                        int iLIZJ = C1621630sBy.LIZJ(28.0f);
                        layoutParams.width = iLIZJ;
                        layoutParams.height = (i2 * iLIZJ) / i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.e, layoutParams);
                    }
                });
                UtilityKotlinExtentionsKt.LJIL(holder.e);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(holder.e);
            }
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null && (c17x2Vw0 = interfaceC1614080rznLIZJ.Vw0(user)) != null) {
                c17x1 = c17x2Vw0.LIZ;
            }
            if (c17x1 != null && (!TextUtils.isEmpty(c17x1.LIZ)) && c17x1.LIZJ.LIZ != FansClubUserStatus.Unknown && (c296130BcO = c17x1.LIZLLL) != null && (iImageModel = c296130BcO.LIZIZ) != null && !CollectionUtils.isEmpty(iImageModel.getUrls())) {
                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                LinearLayout linearLayout = holder.i;
                InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.07Ir
                    @Override // X.InterfaceC1606730rnw
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC1606730rnw
                    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                        holder.j.setText(c17x1.LIZ);
                    }
                };
                companion.getClass();
                ResizableImageLoader.Companion.LIZ(linearLayout, iImageModel, interfaceC1606730rnw, 0.0f);
                UtilityKotlinExtentionsKt.LJIL(holder.i);
                UtilityKotlinExtentionsKt.LJIL(holder.j);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(holder.i);
                UtilityKotlinExtentionsKt.LJIJI(holder.j);
            }
            holder.f.setText(item.LIZJ);
            if (item.LJ) {
                holder.f.setBackgroundResource(R.drawable.__res_0x7f086eab);
                holder.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#67DCA0"));
            }
            List<Integer> list = item.LJI;
            if (list != null && list.contains(3)) {
                holder.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b12b));
            } else {
                String chineseDisplayCountDownRounding = CountDisplayUtil.getChineseDisplayCountDownRounding(item.LIZLLL);
                if (new SSettingKey<Boolean>() { // from class: X.07Is
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    holder.g.setText(item.LJFF);
                } else {
                    TextView textView = holder.g;
                    if (TextUtils.isEmpty(item.LJFF)) {
                        string = holder.g.getContext().getString(R.string.__res_0x7f11a49f, chineseDisplayCountDownRounding);
                    } else {
                        string = item.LJFF;
                    }
                    textView.setText(string);
                }
            }
            if (item.LJII) {
                RoomManageButton roomManageButton = holder.h;
                roomManageButton.c = 0;
                roomManageButton.LIZ();
            } else {
                RoomManageButton roomManageButton2 = holder.h;
                roomManageButton2.c = 1;
                roomManageButton2.LIZ();
            }
            if (holder.b) {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
                if ((c1627510sLSLJFF instanceof C07HW) && (c07hw = (C07HW) c1627510sLSLJFF) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.h, C05F3.LIZ(500L, new ALambdaS226S0300000_3(item, holder, c07hw, 11)));
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.h, C05F3.LIZ(500L, new ALambdaS476S0200000_3(item, holder, 58)));
            }
        }
        LJII(item, holder);
    }
}
