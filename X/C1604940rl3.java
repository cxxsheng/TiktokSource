package X;

import Y.ACListenerS69S0100000_32;
import Y.ARunnableS38S0201000_20;
import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.FitTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.util.AudienceInflateUtil;
import com.bytedance.android.live.room.util.AudienceViewInfo;
import com.bytedance.android.live.room.widget.NoTouchRecyclerView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_RISK_DEFAULT_AVATAR;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0rl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604940rl3 extends C0QXH<C834950WiQ> {
    public DataCenter a;
    public boolean b;
    public final Context c;
    public InterfaceC1604920rl1 d;
    public final ACListenerS69S0100000_32 e = new ACListenerS69S0100000_32(this, 25);
    public final List<C1604930rl2> f = new ArrayList();
    public boolean g;
    public final RecyclerView h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewLIZ;
        Activity activityLIZ = C1295704vQ.LIZ(this.c);
        if (this.b) {
            viewLIZ = AudienceInflateUtil.LIZ(AudienceViewInfo.TTLIVE_VIEW_AUDIENCE_LIST_ITEM_NEW_STYLE, activityLIZ, viewGroup);
        } else {
            viewLIZ = AudienceInflateUtil.LIZ(AudienceViewInfo.TTLIVE_VIEW_AUDIENCE_LIST_ITEM, activityLIZ, viewGroup);
        }
        return new C834950WiQ(viewLIZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IImageModel iImageModelLIZ;
        int i2;
        boolean zBooleanValue;
        String str;
        C834950WiQ c834950WiQ;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C834950WiQ c834950WiQ2 = (C834950WiQ) viewHolder;
        C1604930rl2 c1604930rl2 = (C1604930rl2) ((ArrayList) this.f).get(i);
        c834950WiQ2.getClass();
        c834950WiQ2.a = this.h;
        ACListenerS69S0100000_32 aCListenerS69S0100000_32 = this.e;
        DataCenter dataCenter = this.a;
        if (c1604930rl2 != null && c1604930rl2.LIZ != null) {
            if (c1604930rl2.LIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("user is hidden, rankItem : ");
                sb.append(c1604930rl2);
                ALogger.i("AudienceViewHolder", StringBuilderCache.release(sb));
            }
            HSImageView hSImageView = c834950WiQ2.c;
            if (hSImageView != null && (layoutParams2 = hSImageView.getLayoutParams()) != null) {
                layoutParams2.height = C1621630sBy.LIZJ(26.0f);
                layoutParams2.width = C1621630sBy.LIZJ(26.0f);
                c834950WiQ2.c.requestLayout();
            }
            IBaseUser iBaseUser = c1604930rl2.LIZ;
            if (c1604930rl2.LIZJ) {
                ImageLoader.LJIIJ(c834950WiQ2.c, LIVE_RISK_DEFAULT_AVATAR.INSTANCE.getValue());
            } else if (iBaseUser.getAvatarThumb() != null && !CollectionUtils.isEmpty(iBaseUser.getAvatarThumb().getUrls())) {
                HSImageView hSImageView2 = c834950WiQ2.c;
                IImageModel avatarThumb = iBaseUser.getAvatarThumb();
                int iLIZJ = C1621630sBy.LIZJ(28.0f);
                int iLIZJ2 = C1621630sBy.LIZJ(28.0f);
                if (C671090QDw.LIZ.getValue().booleanValue()) {
                    TransmitHandler transmitHandler = ImageLoader.LIZ;
                    ImageLoader.LJIILJJIL(hSImageView2, avatarThumb, C1621630sBy.LJI().getResources().getDrawable(R.drawable.__res_0x7f086d28), iLIZJ, iLIZJ2, null, null, false);
                } else {
                    LiveImageUtils.LJJ(hSImageView2, avatarThumb, iLIZJ, iLIZJ2, R.drawable.__res_0x7f086d28);
                }
            } else {
                int iLIZJ3 = C1621630sBy.LIZJ(12.0f);
                HSImageView hSImageView3 = c834950WiQ2.c;
                if (C671090QDw.LIZ.getValue().booleanValue()) {
                    TransmitHandler transmitHandler2 = ImageLoader.LIZ;
                    if (hSImageView3 != null) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f086d28);
                        if (iLIZJ3 > 0) {
                            imageRequestBuilderNewBuilderWithResourceId.setResizeOptions(new ResizeOptions(iLIZJ3, iLIZJ3));
                        }
                        hSImageView3.setImageRequest(imageRequestBuilderNewBuilderWithResourceId.build());
                    }
                } else {
                    ImageUtil.LJIILL(hSImageView3, R.drawable.__res_0x7f086d28, iLIZJ3, iLIZJ3);
                }
            }
            HSImageView hSImageView4 = c834950WiQ2.d;
            if (hSImageView4 != null && (layoutParams = hSImageView4.getLayoutParams()) != null) {
                layoutParams.height = C1621630sBy.LIZJ(32.0f);
                layoutParams.width = C1621630sBy.LIZJ(32.0f);
                c834950WiQ2.d.requestLayout();
            }
            IBaseUser iBaseUser2 = c1604930rl2.LIZ;
            if (iBaseUser2.getBorder() != null) {
                C1604960rl5 c1604960rl5 = (C1604960rl5) C1635900sYz.LIZ().getDressData(((C0AXZ) iBaseUser2.getBorder()).LIZIZ(), 11, "AudienceViewHolder: bind");
                if (c1604960rl5 != null) {
                    iImageModelLIZ = c1604960rl5.LIZIZ;
                } else {
                    iImageModelLIZ = ((C0AXZ) iBaseUser2.getBorder()).LIZ();
                }
            } else {
                iImageModelLIZ = null;
            }
            if (!c1604930rl2.LIZJ && iImageModelLIZ != null && !CollectionUtils.isEmpty(iImageModelLIZ.getUrls())) {
                c834950WiQ2.d.setVisibility(0);
                int iLIZJ4 = C1621630sBy.LIZJ(51.0f);
                i2 = 0;
                ImageLoader.LJIILJJIL(c834950WiQ2.d, iImageModelLIZ, null, iLIZJ4, iLIZJ4, null, null, true);
            } else {
                i2 = 0;
                c834950WiQ2.d.setVisibility(8);
            }
            IBaseUser iBaseUser3 = c1604930rl2.LIZ;
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null) {
                zBooleanValue = interfaceC1591810rPsLJ.isAnchor().booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue && !TextUtils.isEmpty(c1604930rl2.LIZLLL)) {
                if (iBaseUser3 != null && (iBaseUser3.isVcdContentAuthorized() || iBaseUser3.isVcdRelationAuthorized())) {
                    str = c1604930rl2.LIZLLL;
                } else {
                    str = "***";
                }
            } else {
                str = "";
            }
            if (!TextUtils.isEmpty(str) && C1808406vv.LIZ()) {
                FitTextView fitTextView = c834950WiQ2.f;
                float fLIZJ = C1621630sBy.LIZJ(20.0f);
                float fLIZJ2 = C1621630sBy.LIZJ(32.0f);
                float fLIZJ3 = C1621630sBy.LIZJ(9.0f);
                if (fitTextView == null) {
                    fLIZJ = 0.0f;
                } else {
                    TextPaint paint = fitTextView.getPaint();
                    paint.setTextSize(fLIZJ3);
                    float fMeasureText = paint.measureText(str) + fitTextView.getPaddingLeft() + fitTextView.getPaddingRight();
                    if (fMeasureText <= fLIZJ2) {
                        fLIZJ2 = fMeasureText;
                    }
                    if (fLIZJ2 >= fLIZJ) {
                        fLIZJ = fLIZJ2;
                    }
                }
                fitTextView.setWidth((int) fLIZJ);
                c834950WiQ2.f.setText(str, TextView.BufferType.NORMAL);
                int i4 = c1604930rl2.LIZIZ;
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            i3 = R.drawable.__res_0x7f0860aa;
                        } else {
                            i3 = R.drawable.__res_0x7f0860a9;
                        }
                    } else {
                        i3 = R.drawable.__res_0x7f0860a8;
                    }
                } else {
                    i3 = R.drawable.__res_0x7f0860a7;
                }
                c834950WiQ2.f.setBackgroundResource(i3);
                c834950WiQ2.f.setVisibility(i2);
                c834950WiQ2.e.setVisibility(8);
                if (!TextUtils.isEmpty(iBaseUser3.getNickName())) {
                    View view = c834950WiQ2.b;
                    Object[] objArr = new Object[4];
                    objArr[i2] = C1621630sBy.LJJIII(R.string.__res_0x7f11a7ae);
                    objArr[1] = iBaseUser3.getNickName();
                    objArr[2] = str;
                    objArr[3] = C1621630sBy.LJJIII(R.string.__res_0x7f118dd4);
                    LiveAccessibilityHelper.LIZ(view, String.format("%s%s%s%s", objArr));
                }
            } else {
                c834950WiQ2.f.setVisibility(8);
                IBaseUseHonor userHonor = iBaseUser3.getUserHonor();
                if (userHonor != null && userHonor.getLevel() > 0) {
                    c834950WiQ2.e.setVisibility(i2);
                    LiveImageUtils.LJIIL(c834950WiQ2.e, userHonor.getLiveIcon(), C1621630sBy.LIZJ(28.0f), C1621630sBy.LIZJ(28.0f));
                } else {
                    c834950WiQ2.e.setVisibility(8);
                }
                if (!TextUtils.isEmpty(iBaseUser3.getNickName())) {
                    View view2 = c834950WiQ2.b;
                    Object[] objArr2 = new Object[2];
                    objArr2[i2] = C1621630sBy.LJJIII(R.string.__res_0x7f11a7ae);
                    objArr2[1] = iBaseUser3.getNickName();
                    LiveAccessibilityHelper.LIZ(view2, String.format("%s%s", objArr2));
                }
            }
            c834950WiQ2.b.setTag(c1604930rl2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c834950WiQ2.b, aCListenerS69S0100000_32);
            UIUtils.setViewVisibility(c834950WiQ2.e, 8);
            String nickName = c1604930rl2.LIZ.getNickName();
            InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
            if (interfaceC1460480o03 != null && interfaceC1460480o03.LIZ()) {
                int adapterPosition = c834950WiQ2.getAdapterPosition() + 1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("观众头像");
                sb2.append(adapterPosition);
                sb2.append("，按钮");
                nickName = StringBuilderCache.release(sb2);
            }
            LiveAccessibilityHelper.LIZ(c834950WiQ2.b, nickName);
            if (c834950WiQ2.a != null && C06KL.LIZIZ(dataCenter)) {
                if (i >= 1) {
                    RecyclerView recyclerView = c834950WiQ2.a;
                    c834950WiQ = (C834950WiQ) recyclerView.getChildViewHolder(recyclerView.getChildAt(i - 1));
                } else {
                    c834950WiQ = null;
                }
                TimonTransmit.android_view_View_post(c834950WiQ2.itemView, new ARunnableS38S0201000_20(c834950WiQ2, i, c834950WiQ, 1));
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("rankItem : ");
        sb3.append(c1604930rl2);
        ALogger.i("updateWatchUser bind null", StringBuilderCache.release(sb3));
    }

    public C1604940rl3(Context context, DataCenter dataCenter, NoTouchRecyclerView noTouchRecyclerView) {
        this.a = dataCenter;
        this.h = noTouchRecyclerView;
        this.c = context;
    }
}
