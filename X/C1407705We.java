package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1407705We {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, View view2, ImageView imageView, DmtTextView dmtTextView, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        if ((i2 & 1) != 0) {
            view = null;
        }
        if ((i2 & 2) != 0) {
            view2 = null;
        }
        if ((i2 & 32) != 0) {
            z = true;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        }
        if ((i2 & 128) != 0) {
            z3 = false;
        }
        if ((i2 & 256) != 0) {
            z4 = false;
        }
        if (i > 0) {
            if (dmtTextView != null) {
                dmtTextView.setText(String.valueOf(i));
            }
            if (z4) {
                if (dmtTextView != null) {
                    dmtTextView.setBackgroundDrawable(null);
                }
            } else if (z3 && dmtTextView != null) {
                dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08060e);
            }
            if (imageView != null) {
                imageView.setSelected(true);
                imageView.setImageResource(R.drawable.im_icon_im_mutil_selected);
            }
            if (z) {
                if (view2 != null) {
                    view2.setBackgroundResource(R.color.__res_0x7f060261);
                    view2.setVisibility(0);
                    view2.setAlpha(1.0f);
                }
            } else if (view2 != null) {
                view2.setVisibility(8);
            }
            if (!z3) {
                if (z2) {
                    if (view != null) {
                        view.setScaleX(1.1f);
                        view.setScaleY(1.1f);
                        return;
                    }
                    return;
                }
                if (view == null) {
                    return;
                }
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                return;
            }
            return;
        }
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        if (z4) {
            if (dmtTextView != null) {
                dmtTextView.setBackgroundResource(R.drawable.im_icon_original_unselected_dark_new_no_padding);
            }
        } else if (z3 && dmtTextView != null) {
            dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080610);
        }
        if (imageView != null) {
            imageView.setSelected(false);
        }
        if (z) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_icon_img_unselected);
            }
        } else if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (z3 || view == null) {
            return;
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }
}
