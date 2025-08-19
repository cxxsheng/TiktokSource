package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfig;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfigSetting;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.ugc.aweme.CFGroupStruct;

/* renamed from: X.1DWZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWZ {
    public View LIZ;
    public TextView LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public final C1693150u3K LJ;

    public final void LIZIZ() {
        C1693150u3K c1693150u3K = this.LJ;
        if (c1693150u3K != null && this.LIZJ == null) {
            this.LIZ = c1693150u3K.LIZ(R.id.y9__res_0x7f0aa481);
            this.LIZIZ = (TextView) c1693150u3K.LIZ(R.id.y_b_res_0x7f0aa484);
            this.LIZJ = c1693150u3K.LIZ(R.id.u01);
            this.LIZLLL = (TextView) c1693150u3K.LIZ(R.id.u02);
        }
    }

    public C1DWZ(C1693150u3K c1693150u3K) {
        this(null, null, null, null);
        this.LJ = c1693150u3K;
    }

    public final int LIZ(int i, Aweme aweme, boolean z) {
        int total;
        View view;
        ImageView imageView;
        String string;
        int total2 = 0;
        if (aweme == null) {
            return 0;
        }
        int iLJ = C1DXD.LJ(i, aweme);
        if (iLJ != 1) {
            if (iLJ != 3) {
                View view2 = this.LIZ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                TextView textView = this.LIZIZ;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view3 = this.LIZJ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            } else {
                LIZIZ();
                View view4 = this.LIZJ;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                View view5 = this.LIZ;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                TextView textView2 = this.LIZIZ;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                if (familiarStoryConfig == null || (string = familiarStoryConfig.LJI()) == null) {
                    string = BrandService.INSTANCE.getString("{social_brand}");
                }
                StoryGroupStruct storyGroup = aweme.getStoryGroup();
                if (storyGroup != null) {
                    total2 = storyGroup.getTotal();
                }
                TextView textView3 = this.LIZLLL;
                if (textView3 != null) {
                    if (TextUtils.isEmpty(string)) {
                        string = BrandService.INSTANCE.getString(R.string.__res_0x7f11677a);
                    }
                    StringBuilder sb = new StringBuilder(string);
                    if (total2 > 0) {
                        sb.append(" · ");
                        sb.append(total2);
                    }
                    textView3.setText(sb.toString());
                    return iLJ;
                }
            }
        } else if (!aweme.isMeteor() && !aweme.isTop()) {
            LIZIZ();
            StoryGroupStruct storyGroup2 = aweme.getStoryGroup();
            if (storyGroup2 != null) {
                total = storyGroup2.getTotal();
            } else {
                CFGroupStruct cFGroupStruct = aweme.cfGroup;
                if (cFGroupStruct != null) {
                    total = cFGroupStruct.total;
                } else {
                    total = 0;
                }
            }
            View view6 = this.LIZ;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            if (C21629519e6.LJJJZ(aweme)) {
                String strLJIJ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJ();
                if (strLJIJ.length() > 0 && (view = this.LIZ) != null) {
                    if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJIJ);
                        lightenImageRequestBuilderLoad.intoImageView(imageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (total > 1) {
                        TextView textView4 = this.LIZIZ;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        TextView textView5 = this.LIZIZ;
                        if (textView5 != null) {
                            textView5.setText(String.valueOf(total));
                        }
                    } else {
                        TextView textView6 = this.LIZIZ;
                        if (textView6 != null) {
                            textView6.setVisibility(8);
                        }
                    }
                } else {
                    View view7 = this.LIZ;
                    if (view7 != null) {
                        view7.setVisibility(8);
                    }
                    TextView textView7 = this.LIZIZ;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                }
            } else if (total > 1) {
                TextView textView8 = this.LIZIZ;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
                TextView textView9 = this.LIZIZ;
                if (textView9 != null) {
                    textView9.setText(String.valueOf(total));
                }
            } else {
                TextView textView10 = this.LIZIZ;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
            }
            View view8 = this.LIZJ;
            if (view8 != null) {
                view8.setVisibility(8);
                return iLJ;
            }
        } else {
            View view9 = this.LIZ;
            if (view9 != null) {
                view9.setVisibility(8);
            }
            TextView textView11 = this.LIZIZ;
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            View view10 = this.LIZJ;
            if (view10 != null) {
                view10.setVisibility(8);
                return iLJ;
            }
        }
        return iLJ;
    }

    public C1DWZ(View view, TextView textView, View view2, TextView textView2) {
        this.LIZ = view;
        this.LIZIZ = textView;
        this.LIZJ = view2;
        this.LIZLLL = textView2;
    }
}
