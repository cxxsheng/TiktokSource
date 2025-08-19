package X;

import Y.ACListenerS34S0300000_35;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.image.BdpMediaPickConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0wMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782170wMu extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Activity a;
    public ArrayList<BdpMediaEntity> b;
    public final ArrayList<BdpMediaEntity> c;
    public final long d;
    public final long e;
    public InterfaceC1782250wN2 f = null;
    public final BdpActivityResultRequest.Callback g;
    public final int h;
    public final C1782210wMy i;

    public final int getItemWidth() {
        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(this.a);
        int i = BdpMediaPickConfig.GridSpanCount;
        return (screenAvailableWidth / i) - i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = this.h;
        if (i != 1 && i != 2) {
            return this.b.size();
        }
        return this.b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            int i2 = this.h;
            if (i2 == 2 || i2 == 1) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1 && i != 2) {
            return new C1782200wMx(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0592, viewGroup, false));
        }
        return new C1781680wM7(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0588, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strRelease;
        String str;
        if (viewHolder instanceof C1781680wM7) {
            C1781680wM7 c1781680wM7 = (C1781680wM7) viewHolder;
            int i2 = this.h;
            if (i2 == 1) {
                c1781680wM7.a.setText(ResUtils.getString(R.string.__res_0x7f110ce3));
                return;
            } else {
                if (i2 != 2) {
                    return;
                }
                c1781680wM7.a.setText(ResUtils.getString(R.string.__res_0x7f110ce4));
                return;
            }
        }
        int i3 = this.h;
        if (i3 == 1 || i3 == 2) {
            i--;
        }
        if (viewHolder instanceof C1782200wMx) {
            C1782200wMx c1782200wMx = (C1782200wMx) viewHolder;
            BdpMediaEntity bdpMediaEntity = this.b.get(i);
            int i4 = 0;
            if (bdpMediaEntity.mediaType == 3) {
                String strLIZ = C1781670wM6.LIZ(this.a, bdpMediaEntity.id);
                if (strLIZ != null && new File(strLIZ).exists()) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(strLIZ));
                    bdpLoadImageOptions.centerCrop();
                    bdpLoadImageOptions.resize(getItemWidth(), getItemWidth());
                    bdpLoadImageOptions.into(c1782200wMx.a);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.a, bdpLoadImageOptions);
                } else {
                    C1782210wMy c1782210wMy = this.i;
                    String str2 = bdpMediaEntity.path;
                    ImageView imageView = c1782200wMx.a;
                    c1782210wMy.getClass();
                    C1782210wMy.LIZ(str2, imageView);
                }
                c1782200wMx.e.setVisibility(0);
                long j = bdpMediaEntity.a;
                int i5 = (int) (j / 3600000);
                int i6 = (int) ((j % 3600000) / 60000);
                int i7 = (int) ((j % 60000) / 1000);
                StringBuilder sb = StringBuilderCache.get();
                String str3 = "";
                if (i5 <= 0) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i5);
                    sb2.append(Constants.COLON_SEPARATOR);
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                if (i6 >= 10) {
                    str = "";
                } else {
                    str = "0";
                }
                sb.append(str);
                sb.append(i6);
                sb.append(Constants.COLON_SEPARATOR);
                if (i7 < 10) {
                    str3 = "0";
                }
                sb.append(str3);
                sb.append(i7);
                c1782200wMx.d.setText(StringBuilderCache.release(sb));
            } else {
                BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(bdpMediaEntity.path));
                bdpLoadImageOptions2.centerCrop();
                bdpLoadImageOptions2.resize(getItemWidth(), getItemWidth());
                bdpLoadImageOptions2.into(c1782200wMx.a);
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.a, bdpLoadImageOptions2);
                c1782200wMx.e.setVisibility(4);
            }
            boolean zContains = this.c.contains(bdpMediaEntity);
            View view = c1782200wMx.c;
            if (!zContains) {
                i4 = 4;
            }
            view.setVisibility(i4);
            c1782200wMx.b.setSelected(zContains);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1782200wMx.a, new ACListenerS34S0300000_35(bdpMediaEntity, c1782200wMx, this, 5));
        }
    }

    public C1782170wMu(Activity activity, int i, ArrayList arrayList, ArrayList arrayList2, int i2, long j, C1782150wMs c1782150wMs) {
        this.c = new ArrayList<>();
        this.h = 0;
        this.a = activity;
        if (arrayList2 != null) {
            this.c = arrayList2;
        }
        this.b = arrayList;
        this.d = i2;
        this.e = j;
        this.h = i;
        this.g = c1782150wMs;
        this.i = new C1782210wMy();
    }
}
