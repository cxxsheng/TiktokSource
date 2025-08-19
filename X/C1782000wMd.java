package X;

import Y.ACListenerS34S0300000_35;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0wMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782000wMd extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public ArrayList<MediaEntity> a;
    public final Context b;
    public ArrayList<MediaEntity> c;
    public final long d;
    public final long e;
    public final int f;
    public final C1782060wMj g;
    public InterfaceC1782020wMf h = null;

    public final int getItemWidth() {
        return (C496360JRv.LJII(this.b) / 3) - 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = this.f;
        if (i != 1 && i != 2) {
            return this.a.size();
        }
        return this.a.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.f;
        if ((i2 != 2 && i2 != 1) || i != 0) {
            return 1;
        }
        return 0;
    }

    public final int LLLLIL(MediaEntity mediaEntity) {
        if (this.c.size() <= 0) {
            return -1;
        }
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i).a.equals(mediaEntity.a)) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C1781620wM1(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2578, viewGroup, false));
        }
        if (i == 1) {
            return new C1781750wME(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2599, viewGroup, false));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
        Context context;
        int i2;
        if (viewHolder instanceof C1781620wM1) {
            C1781620wM1 c1781620wM1 = (C1781620wM1) viewHolder;
            int i3 = this.f;
            if (i3 == 1) {
                c1781620wM1.a.setText(this.b.getString(R.string.__res_0x7f115afc));
                return;
            } else {
                if (i3 != 2) {
                    return;
                }
                c1781620wM1.a.setText(this.b.getString(R.string.__res_0x7f115afd));
                return;
            }
        }
        int i4 = this.f;
        if (i4 == 1 || i4 == 2) {
            i--;
        }
        if (viewHolder instanceof C1781750wME) {
            C1781750wME c1781750wME = (C1781750wME) viewHolder;
            MediaEntity mediaEntity = this.a.get(i);
            if (mediaEntity.d == 3) {
                String videoThumbPath = ImageUtil.getVideoThumbPath(this.b, mediaEntity.f);
                if (videoThumbPath != null && new File(videoThumbPath).exists()) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(videoThumbPath));
                    bdpLoadImageOptions.centerCrop();
                    bdpLoadImageOptions.resize(getItemWidth(), getItemWidth());
                    bdpLoadImageOptions.into(c1781750wME.a);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.b, bdpLoadImageOptions);
                } else {
                    C1782060wMj c1782060wMj = this.g;
                    String str = mediaEntity.a;
                    ImageView imageView = c1781750wME.a;
                    c1782060wMj.getClass();
                    C1782060wMj.LIZ(str, imageView);
                }
            } else {
                BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(mediaEntity.a));
                bdpLoadImageOptions2.centerCrop();
                bdpLoadImageOptions2.resize(getItemWidth(), getItemWidth());
                bdpLoadImageOptions2.into(c1781750wME.a);
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.b, bdpLoadImageOptions2);
            }
            int i5 = 0;
            if (mediaEntity.d == 3) {
                c1781750wME.e.setVisibility(0);
                c1781750wME.d.setText(IOUtils.getSizeByUnit(mediaEntity.e));
            } else {
                c1781750wME.e.setVisibility(4);
            }
            int iLLLLIL = LLLLIL(mediaEntity);
            View view = c1781750wME.c;
            if (iLLLLIL < 0) {
                i5 = 4;
            }
            view.setVisibility(i5);
            ImageView imageView2 = c1781750wME.b;
            if (iLLLLIL >= 0) {
                context = this.b;
                i2 = R.drawable.__res_0x7f0847f8;
            } else {
                context = this.b;
                i2 = R.drawable.__res_0x7f0847f9;
            }
            imageView2.setImageDrawable(ResUtils.getDrawable(context, i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1781750wME.a, new ACListenerS34S0300000_35(mediaEntity, c1781750wME, this, 6));
        }
    }

    public C1782000wMd(int i, ArrayList<MediaEntity> arrayList, Context context, ArrayList<MediaEntity> arrayList2, int i2, long j) {
        this.c = new ArrayList<>();
        this.f = 0;
        if (arrayList2 != null) {
            this.c = arrayList2;
        }
        this.d = i2;
        this.e = j;
        this.a = arrayList;
        this.b = context;
        this.f = i;
        this.g = new C1782060wMj();
    }
}
