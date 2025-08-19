package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.entity.Folder;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.R;
import java.text.MessageFormat;
import java.util.ArrayList;

/* renamed from: X.0wMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782110wMo extends BaseAdapter {
    public ArrayList<Folder> a;
    public final LayoutInflater b;
    public final Context c;
    public int d;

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

    public C1782110wMo(ArrayList<Folder> arrayList, Context context) {
        this.b = (LayoutInflater) context.getSystemService("layout_inflater");
        this.a = arrayList;
        this.c = context;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C1782120wMp c1782120wMp;
        int i2 = 0;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d2588, viewGroup, false);
            c1782120wMp = new C1782120wMp(view);
        } else {
            c1782120wMp = (C1782120wMp) view.getTag();
        }
        Folder folder = this.a.get(i);
        if (folder.c.size() > 0) {
            MediaEntity mediaEntity = folder.c.get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(mediaEntity.a);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(StringBuilderCache.release(sb)));
            bdpLoadImageOptions.into(c1782120wMp.LIZ);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.c, bdpLoadImageOptions);
        } else {
            c1782120wMp.LIZ.setImageDrawable(ResUtils.getDrawable(this.c, R.drawable.__res_0x7f084807));
        }
        c1782120wMp.LIZJ.setText(folder.a);
        c1782120wMp.LIZLLL.setText(MessageFormat.format("{0}{1}", Integer.valueOf(folder.c.size()), C496360JRv.LJIIJJI(R.string.__res_0x7f115985)));
        ImageView imageView = c1782120wMp.LIZIZ;
        if (this.d != i) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        return view;
    }
}
