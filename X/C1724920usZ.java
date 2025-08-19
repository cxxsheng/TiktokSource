package X;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.OperateInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724920usZ extends AbstractC1708480uS3 {
    public static final /* synthetic */ int f = 0;
    public AvatarImageView a;
    public DuxTextView b;
    public DuxTextView c;
    public DuxTextView d;
    public DuxTextView e;

    @Override // X.C574150MXa
    public final void k2() {
        h2(R.id.k_s_res_0x7f0a4cc9);
        this.a = (AvatarImageView) h2(R.id.k4s);
        this.b = (DuxTextView) h2(R.id.k_m_res_0x7f0a4cc3);
        this.c = (DuxTextView) h2(R.id.k_j_res_0x7f0a4c48);
        this.d = (DuxTextView) h2(R.id.ld5);
        this.e = (DuxTextView) h2(R.id.lea);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1724920usZ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C574150MXa
    public final void bind(OperateInfo operateInfo, int i) {
        DuxTextView duxTextView;
        Context context;
        Context context2;
        OperateInfo operateInfo2 = operateInfo;
        Intrinsics.checkNotNullParameter(operateInfo2, "operateInfo");
        UrlModel urlModelLIZ = operateInfo2.LIZ();
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.a);
        frescoLoadParams.setUrlModel(urlModelLIZ);
        frescoLoadParams.setCallerId("cause_GroupOperateViewHolder");
        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Ln4
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                if (th == null) {
                    th = new Exception();
                }
                IMLog.e("updateChatWallpaper fresco load fail", th);
            }
        });
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView2 = this.b;
        String str = "";
        if (duxTextView2 != null) {
            String strLJ = operateInfo2.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            duxTextView2.setText(strLJ);
        }
        Integer numLIZLLL = operateInfo2.LIZLLL();
        if (numLIZLLL != null) {
            if (numLIZLLL.intValue() == 0) {
                DuxTextView duxTextView3 = this.c;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(8);
                }
            } else if (numLIZLLL != null) {
                if (numLIZLLL.intValue() == 2) {
                    DuxTextView duxTextView4 = this.c;
                    if (duxTextView4 != null && (context2 = duxTextView4.getContext()) != null) {
                        DuxTextView duxTextView5 = this.c;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(0);
                        }
                        if (C1865790yXm.LJIILJJIL()) {
                            DuxTextView duxTextView6 = this.c;
                            if (duxTextView6 != null) {
                                duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                            }
                        } else {
                            DuxTextView duxTextView7 = this.c;
                            if (duxTextView7 != null) {
                                duxTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9"));
                            }
                        }
                        DuxTextView duxTextView8 = this.c;
                        if (duxTextView8 != null) {
                            duxTextView8.setBackgroundResource(R.drawable.im_bg_fans_group_manager_tag);
                        }
                        DuxTextView duxTextView9 = this.c;
                        if (duxTextView9 != null) {
                            duxTextView9.setText(context2.getText(R.string.__res_0x7f114420));
                        }
                    }
                } else if (numLIZLLL.intValue() == 1 && (duxTextView = this.c) != null && (context = duxTextView.getContext()) != null) {
                    DuxTextView duxTextView10 = this.c;
                    if (duxTextView10 != null) {
                        duxTextView10.setVisibility(0);
                    }
                    DuxTextView duxTextView11 = this.c;
                    if (duxTextView11 != null) {
                        duxTextView11.setVisibility(0);
                    }
                    DuxTextView duxTextView12 = this.c;
                    if (duxTextView12 != null) {
                        duxTextView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
                    }
                    DuxTextView duxTextView13 = this.c;
                    if (duxTextView13 != null) {
                        duxTextView13.setBackgroundResource(R.drawable.im_bg_fans_group_ower_tag);
                    }
                    DuxTextView duxTextView14 = this.c;
                    if (duxTextView14 != null) {
                        duxTextView14.setText(context.getText(R.string.__res_0x7f1141b5));
                    }
                }
            }
        }
        DuxTextView duxTextView15 = this.d;
        if (duxTextView15 != null) {
            duxTextView15.setMovementMethod(LinkMovementMethod.getInstance());
        }
        DuxTextView duxTextView16 = this.d;
        if (duxTextView16 != null) {
            CharSequence charSequence = operateInfo2.LJIIJ;
            if (charSequence == null) {
                charSequence = "";
            }
            duxTextView16.setText(charSequence);
        }
        DuxTextView duxTextView17 = this.e;
        if (duxTextView17 != null) {
            String strLIZJ = operateInfo2.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            duxTextView17.setText(str);
        }
    }
}
