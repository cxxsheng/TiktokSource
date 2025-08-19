package com.bytedance.android.livesdk.floatwindow;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public class LiveFloatWindowManager {
    public static final Map<String, AbsFloatWindow> LIZ = new HashMap();
    public static final String LIZIZ = "live_default_window";

    /* loaded from: classes25.dex */
    public static class Builder {
        public final Context LIZ;
        public View LIZIZ;
        public int LJFF;
        public int LJI;
        public int LJIIIZ;
        public int LJIIJ;
        public int LJIIJJI;
        public int LJIIL;
        public int LJIILIIL;
        public int LJIILJJIL;
        public int LJIILL;
        public int LJIILLIIL;
        public TimeInterpolator LJIJI;
        public boolean LJIJJLI;
        public IViewStateListener LJIL;
        public boolean LJJ;
        public long LJJI;
        public TimeInterpolator LJJIFFI;
        public boolean LJJII;
        public int LIZJ = -2;
        public int LIZLLL = -2;
        public final int LJ = 8388659;
        public final boolean LJII = true;
        public int LJIIIIZZ = 3;
        public boolean LJIIZILJ = true;
        public long LJIJ = 300;
        public String LJIJJ = LiveFloatWindowManager.LIZIZ;
        public String LJJIII = "";
        public int LJJIIJ = -1;

        public void build() {
            Map<String, AbsFloatWindow> map = LiveFloatWindowManager.LIZ;
            if (((HashMap) map).containsKey(this.LJIJJ) || this.LIZIZ == null) {
                return;
            }
            HashMap map2 = (HashMap) map;
            map2.put(this.LJIJJ, new LiveFloatWindow(this));
        }

        public Builder() {
        }

        public Builder setDesktopShow(boolean z) {
            this.LJIJJLI = z;
            return this;
        }

        public Builder setDragLandingMarginIsSame(boolean z) {
            this.LJIIZILJ = z;
            return this;
        }

        public Builder setFlag(int i) {
            this.LJJIIJ = i;
            return this;
        }

        public Builder setHeight(int i) {
            this.LIZLLL = i;
            return this;
        }

        public Builder setInsideWindow(boolean z) {
            this.LJJ = z;
            return this;
        }

        public Builder setMoveType(int i) {
            this.LJIIIIZZ = i;
            return this;
        }

        public Builder setNeedBanRecord(boolean z) {
            this.LJJII = z;
            return this;
        }

        public Builder setTag(String str) {
            this.LJIJJ = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.LJJIII = str;
            return this;
        }

        public Builder setView(View view) {
            this.LIZIZ = view;
            return this;
        }

        public Builder setViewStateListener(IViewStateListener iViewStateListener) {
            this.LJIL = iViewStateListener;
            return this;
        }

        public Builder setWidth(int i) {
            this.LIZJ = i;
            return this;
        }

        public Builder setX(int i) {
            this.LJFF = i;
            return this;
        }

        public Builder setY(int i) {
            this.LJI = i;
            return this;
        }

        public Builder(Context context) {
            this.LIZ = context;
        }

        public Builder setMargin(int i, int i2) {
            this.LJIIIZ = i;
            this.LJIIJ = i2;
            return this;
        }

        public Builder setMoveStyle(long j, TimeInterpolator timeInterpolator) {
            this.LJIJ = j;
            this.LJIJI = timeInterpolator;
            return this;
        }

        public Builder setShowEnterAnimator(long j, TimeInterpolator timeInterpolator) {
            this.LJJI = j;
            this.LJJIFFI = timeInterpolator;
            return this;
        }

        public Builder setLandingMargin(int i, int i2, int i3, int i4) {
            this.LJIILIIL = i;
            this.LJIILL = i2;
            this.LJIILJJIL = i3;
            this.LJIILLIIL = i4;
            return this;
        }

        public Builder setMargin(int i, int i2, int i3, int i4) {
            this.LJIIIZ = i;
            this.LJIIJJI = i2;
            this.LJIIJ = i3;
            this.LJIIL = i4;
            return this;
        }
    }

    public static Builder with(Context context) {
        return new Builder(context);
    }

    public static AbsFloatWindow get(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return (AbsFloatWindow) ((HashMap) LIZ).get(str);
    }
}
