package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouch;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.image.ImageInfo;
import com.ss.android.newmedia.app.LargeImageDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import pl.droidsonroids.gif.GifDrawable;

/* renamed from: X.1H1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2355191H1e extends PagerAdapter {
    public final LinkedList<View> a = new LinkedList<>();
    public final List<ImageInfo> b = new ArrayList();
    public final LayoutInflater c;
    public final /* synthetic */ LargeImageDialog d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    public final ImageInfo LJJI(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return (ImageInfo) ((ArrayList) this.b).get(i);
        }
        return null;
    }

    public final void LJJIII(List<ImageInfo> list) {
        ((ArrayList) this.b).clear();
        if (list != null) {
            ((ArrayList) this.b).addAll(list);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        if (((ArrayList) this.b).isEmpty()) {
            return -2;
        }
        return super.getItemPosition(obj);
    }

    public final void LJJ(C2355201H1f c2355201H1f) {
        Bitmap bitmapLIZIZ;
        c2355201H1f.LJFF.setVisibility(8);
        ImageInfo imageInfo = c2355201H1f.LIZ;
        if (imageInfo != null && imageInfo.mUri != null) {
            c2355201H1f.LIZJ.setVisibility(0);
            c2355201H1f.LIZJ.setProgress(0);
            c2355201H1f.LIZLLL.setVisibility(0);
            c2355201H1f.LIZLLL.setText("");
            LargeImageDialog largeImageDialog = this.d;
            largeImageDialog.safelySetViewEnabled(largeImageDialog.mDownloadView, false);
            C2355261H1l<String, Bitmap> c2355261H1l = this.d.mCache;
            if (c2355261H1l != null && (bitmapLIZIZ = c2355261H1l.LIZIZ(c2355201H1f.LIZ.mUri)) != null) {
                LJJIFFI(c2355201H1f, bitmapLIZIZ);
                return;
            } else {
                this.d.getClass();
                LJJII(c2355201H1f.LIZ.mUri, null);
                return;
            }
        }
        c2355201H1f.LIZJ.setVisibility(8);
    }

    public C2355191H1e(LargeImageDialog largeImageDialog, Context context) {
        this.d = largeImageDialog;
        this.c = LayoutInflater.from(context);
    }

    public final void LJJIFFI(C2355201H1f c2355201H1f, Object obj) {
        if (c2355201H1f == null) {
            return;
        }
        c2355201H1f.LIZJ.setVisibility(8);
        c2355201H1f.LIZLLL.setVisibility(8);
        if (obj == null) {
            c2355201H1f.LJFF.setVisibility(8);
            LargeImageDialog largeImageDialog = this.d;
            largeImageDialog.safelySetViewEnabled(largeImageDialog.mDownloadView, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.d.mContext, R.string.__res_0x7f114db1, 0));
            MobClickCombiner.onEvent(this.d.mContext, "image", "fail");
            return;
        }
        c2355201H1f.LJFF.setVisibility(0);
        c2355201H1f.LJI.setVisibility(8);
        LargeImageDialog largeImageDialog2 = this.d;
        largeImageDialog2.safelySetViewEnabled(largeImageDialog2.mDownloadView, true);
        if (obj instanceof Bitmap) {
            c2355201H1f.LJFF.setImageBitmap((Bitmap) obj);
        } else {
            if (!(obj instanceof GifDrawable)) {
                return;
            }
            c2355201H1f.LJFF.setImageDrawable((Drawable) obj);
        }
    }

    public final void LJJII(String str, Object obj) {
        ImageInfo imageInfo;
        C2355201H1f c2355201H1f = null;
        if (this.d.mViewPager != null && !StringUtils.isEmpty(str)) {
            int childCount = this.d.mViewPager.getChildCount();
            int i = 0;
            C2355201H1f c2355201H1f2 = null;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d.mViewPager, i).getTag();
                if (tag instanceof C2355201H1f) {
                    c2355201H1f2 = (C2355201H1f) tag;
                }
                if (c2355201H1f2 != null && (imageInfo = c2355201H1f2.LIZ) != null && str.equals(imageInfo.mUri)) {
                    c2355201H1f = c2355201H1f2;
                    break;
                }
                i++;
            }
        }
        LJJIFFI(c2355201H1f, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) throws Throwable {
        final C2355201H1f c2355201H1f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (this.a.size() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.a.removeFirst()) != null) {
            c2355201H1f = (C2355201H1f) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getTag();
        } else {
            c2355201H1f = new C2355201H1f(this.d);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d05db, viewGroup, false);
            boolean z = this.d.mFitToScreen;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2355201H1f.LJII.mCloseListener);
            c2355201H1f.LIZJ = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.progress);
            c2355201H1f.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2x);
            c2355201H1f.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            c2355201H1f.LJFF = (ImageViewTouch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jnf);
            c2355201H1f.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0ho_res_0x7f0aac9c);
            if (z) {
                c2355201H1f.LJFF.setFitToWidth(true);
            }
            ViewCompat.setLayerType(c2355201H1f.LJFF, 1, null);
            c2355201H1f.LIZJ.setVisibility(8);
            c2355201H1f.LJFF.setMyOnClickListener(c2355201H1f.LJII.mCloseListener);
            c2355201H1f.LJFF.setDoubleTapListener(new ImageViewTouch.OnImageViewTouchDoubleTapListener() { // from class: X.1H1g
                @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouch.OnImageViewTouchDoubleTapListener
                public final void onDoubleTap() {
                    c2355201H1f.LJII.onEvent("zoom_in");
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c2355201H1f);
        }
        ImageInfo imageInfo = this.d.mList.get(i);
        c2355201H1f.getClass();
        c2355201H1f.LIZ = imageInfo;
        c2355201H1f.LIZIZ = null;
        List<ImageInfo> list = this.d.mThumbImageInfoList;
        if (list != null && list.size() >= i + 1) {
            this.d.mThumbImageInfoList.get(i);
        }
        String str = imageInfo.mKey;
        if (str != null) {
            c2355201H1f.LIZIZ = this.d.mImageMgr.getImageName(str);
        }
        LJJ(c2355201H1f);
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        C2355201H1f c2355201H1f;
        if (obj == null) {
            return;
        }
        View view = (View) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        this.a.addFirst(view);
        Object tag = view.getTag();
        if ((tag instanceof C2355201H1f) && (c2355201H1f = (C2355201H1f) tag) != null) {
            c2355201H1f.LIZ = null;
            c2355201H1f.LIZIZ = null;
            c2355201H1f.LJFF.clear();
        }
    }
}
