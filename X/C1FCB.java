package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS134S0201000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCB extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC701260RVx a;
    public final List<UploadPicData> b;
    public int c;
    public UploadPicData d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1FCB(C701240RVv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = new ArrayList();
        this.c = -1;
    }

    public final void LLLLIL(int i, List list) {
        C620802Nn.LIZ(new ALambdaS134S0201000_50(this, (C1FCB) list, (List<UploadPicData>) i, 3));
    }

    public final void LLLLJI(int i, boolean z) {
        String imgPath;
        boolean zIsSafeChecking;
        UploadPicData uploadPicData = (UploadPicData) ((ArrayList) this.b).get(i);
        this.d = uploadPicData;
        InterfaceC701260RVx interfaceC701260RVx = this.a;
        if (uploadPicData != null) {
            imgPath = uploadPicData.getImgPath();
        } else {
            imgPath = null;
        }
        if (imgPath == null) {
            imgPath = "";
        }
        UploadPicData uploadPicData2 = this.d;
        if (uploadPicData2 != null) {
            zIsSafeChecking = uploadPicData2.isSafeChecking();
        } else {
            zIsSafeChecking = false;
        }
        interfaceC701260RVx.LJ("", imgPath, zIsSafeChecking);
        if (z) {
            notifyDataSetChanged();
        }
        this.c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e1d, parent, false);
        CircleDraweeView circleDraweeView = (CircleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.myr);
        circleDraweeView.l = true;
        circleDraweeView.setRectFRadius(UIUtils.dip2Px(6.0f));
        int i2 = CircleDraweeView.f13679m;
        circleDraweeView.setClipStyle(1);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C1FCD c1fcd = new C1FCD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FCC
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C1FCB c1fcb = this.d;
                C1FCD c1fcd2 = c1fcd;
                c1fcb.getClass();
                int adapterPosition = c1fcd2.getAdapterPosition();
                if (adapterPosition >= 0 && adapterPosition < ((ArrayList) c1fcb.b).size()) {
                    int i3 = c1fcb.c;
                    if (adapterPosition == i3) {
                        c1fcb.d = null;
                        c1fcb.notifyItemChanged(i3);
                        c1fcb.a.LIZ("");
                        c1fcb.c = -1;
                        return;
                    }
                    if (((UploadPicData) ((ArrayList) c1fcb.b).get(adapterPosition)).isSafeChecking()) {
                        return;
                    }
                    c1fcb.LLLLJI(adapterPosition, true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(800L);
            }
        });
        return c1fcd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean zAreEqual;
        int i2;
        String imgPath;
        String imgPath2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C1FCD)) {
            return;
        }
        UploadPicData uploadPicData = (UploadPicData) ((ArrayList) this.b).get(i);
        C1FCD c1fcd = (C1FCD) holder;
        ImageView imageView = c1fcd.a;
        UploadPicData uploadPicData2 = this.d;
        if (uploadPicData2 != null && (imgPath = uploadPicData2.getImgPath()) != null && imgPath.length() != 0) {
            String imgPath3 = uploadPicData2.getImgPath();
            if (uploadPicData != null) {
                imgPath2 = uploadPicData.getImgPath();
            } else {
                imgPath2 = null;
            }
            zAreEqual = Intrinsics.areEqual(imgPath3, imgPath2);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (-1 != uploadPicData.getSelectIndex()) {
            c1fcd.d.setVisibility(0);
            c1fcd.d.setText(String.valueOf(uploadPicData.getSelectIndex()));
        } else {
            c1fcd.d.setVisibility(8);
        }
        String string = Uri.fromFile(new File(uploadPicData.getImgPath())).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Context context = c1fcd.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, 50.0f);
        AVFrescoHelper.bindImage(c1fcd.b, string, iDip2Px, iDip2Px);
        if (uploadPicData.getMediaType() == 1) {
            c1fcd.c.setVisibility(8);
        } else {
            TextView textView = c1fcd.c;
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf((uploadPicData.getDuration() * 1.0f) / 1000)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append('s');
            textView.setText(StringBuilderCache.release(sb));
            textView.setVisibility(0);
        }
        if (uploadPicData.isSafeChecking()) {
            c1fcd.e.setVisibility(0);
        } else {
            c1fcd.e.setVisibility(8);
        }
    }
}
