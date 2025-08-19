package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.media.BdpFolder;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.text.MessageFormat;
import java.util.ArrayList;

/* renamed from: X.0wMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782190wMw extends BaseAdapter {
    public ArrayList<BdpFolder> a;
    public final Context b;
    public int c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.a.get(i);
    }

    public C1782190wMw(ArrayList<BdpFolder> arrayList, Context context) {
        this.a = arrayList;
        this.b = context;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C1782220wMz c1782220wMz;
        int i2 = 0;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), R.layout.__res_0x7f0d058b, viewGroup, false);
            c1782220wMz = new C1782220wMz(view);
        } else {
            c1782220wMz = (C1782220wMz) view.getTag();
        }
        BdpFolder bdpFolder = this.a.get(i);
        if (bdpFolder.c.size() > 0) {
            BdpMediaEntity bdpMediaEntity = bdpFolder.c.get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(bdpMediaEntity.path);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(StringBuilderCache.release(sb)));
            bdpLoadImageOptions.targetView = c1782220wMz.LIZ;
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.b, bdpLoadImageOptions);
        } else {
            c1782220wMz.LIZ.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0809d2));
        }
        c1782220wMz.LIZJ.setText(bdpFolder.a);
        c1782220wMz.LIZLLL.setText(MessageFormat.format("{0}{1}", Integer.valueOf(bdpFolder.c.size()), UIUtils.getString(this.b, R.string.__res_0x7f110c92)));
        ImageView imageView = c1782220wMz.LIZIZ;
        if (this.c != i) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        return view;
    }
}
