package androidx.navigation;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.ActivityOptionsCompat;
import androidx.navigation.Navigator;
import kotlin.jvm.internal.Intrinsics;

@Navigator.Name("activity")
/* loaded from: classes43.dex */
public class ActivityNavigator extends Navigator<Destination> {
    public final Context getContext() {
        return null;
    }

    @Override // androidx.navigation.Navigator
    public final NavDestination LIZ() {
        return new Destination(this);
    }

    /* loaded from: classes49.dex */
    public static final class Extras {

        public static final class Builder {
            public int LIZ;
            public ActivityOptionsCompat LIZIZ;

            public final Extras build() {
                return new Extras(this.LIZ, this.LIZIZ);
            }

            public final Builder addFlags(int i) {
                this.LIZ = i | this.LIZ;
                return this;
            }

            public final Builder setActivityOptions(ActivityOptionsCompat activityOptions) {
                Intrinsics.checkNotNullParameter(activityOptions, "activityOptions");
                this.LIZIZ = activityOptions;
                return this;
            }
        }

        public Extras(int i, ActivityOptionsCompat activityOptionsCompat) {
        }
    }

    public static class Destination extends NavDestination {
        public Intent j;
        public String k;

        @Override // androidx.navigation.NavDestination
        public final int hashCode() {
            int iFilterHashCode;
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.j;
            int iHashCode2 = 0;
            if (intent != null) {
                iFilterHashCode = intent.filterHashCode();
            } else {
                iFilterHashCode = 0;
            }
            int i = (iHashCode + iFilterHashCode) * 31;
            String str = this.k;
            if (str != null) {
                iHashCode2 = str.hashCode();
            }
            return i + iHashCode2;
        }

        @Override // androidx.navigation.NavDestination
        public final String toString() {
            String action;
            Intent intent = this.j;
            ComponentName component = null;
            if (intent != null) {
                component = intent.getComponent();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (component != null) {
                sb.append(" class=");
                sb.append(component.getClassName());
            } else {
                Intent intent2 = this.j;
                if (intent2 != null && (action = intent2.getAction()) != null) {
                    sb.append(" action=");
                    sb.append(action);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }

        public final Destination setDataPattern(String str) {
            this.k = str;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator<? extends Destination> activityNavigator) {
            super(activityNavigator);
            Intrinsics.checkNotNullParameter(activityNavigator, "activityNavigator");
        }

        public final Destination setAction(String str) {
            if (this.j == null) {
                this.j = new Intent();
            }
            Intent intent = this.j;
            Intrinsics.checkNotNull(intent);
            intent.setAction(str);
            return this;
        }

        public final Destination setComponentName(ComponentName componentName) {
            if (this.j == null) {
                this.j = new Intent();
            }
            Intent intent = this.j;
            Intrinsics.checkNotNull(intent);
            intent.setComponent(componentName);
            return this;
        }

        public final Destination setData(Uri uri) {
            if (this.j == null) {
                this.j = new Intent();
            }
            Intent intent = this.j;
            Intrinsics.checkNotNull(intent);
            intent.setData(uri);
            return this;
        }

        public final Destination setTargetPackage(String str) {
            if (this.j == null) {
                this.j = new Intent();
            }
            Intent intent = this.j;
            Intrinsics.checkNotNull(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof Destination) && super.equals(obj)) {
                Intent intent = this.j;
                if (intent != null) {
                    if (!intent.filterEquals(((Destination) obj).j)) {
                        return false;
                    }
                } else if (((Destination) obj).j != null) {
                    return false;
                }
                if (Intrinsics.areEqual(this.k, ((Destination) obj).k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
    }
}
