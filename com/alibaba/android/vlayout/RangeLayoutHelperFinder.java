package com.alibaba.android.vlayout;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes46.dex */
public class RangeLayoutHelperFinder extends LayoutHelperFinder {
    public List<LayoutHelperItem> mLayoutHelperItems = new LinkedList();
    public List<LayoutHelper> mLayoutHelpers = new LinkedList();
    public List<LayoutHelper> mReverseLayoutHelpers = new LinkedList();
    public LayoutHelperItem[] mSortedLayoutHelpers = null;
    public Comparator<LayoutHelperItem> mLayoutHelperItemComparator = new Comparator<LayoutHelperItem>() { // from class: com.alibaba.android.vlayout.RangeLayoutHelperFinder.1
        @Override // java.util.Comparator
        public int compare(LayoutHelperItem layoutHelperItem, LayoutHelperItem layoutHelperItem2) {
            return layoutHelperItem.getStartPosition() - layoutHelperItem2.getStartPosition();
        }
    };

    @Override // com.alibaba.android.vlayout.LayoutHelperFinder
    public List<LayoutHelper> getLayoutHelpers() {
        return this.mLayoutHelpers;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelperFinder
    public List<LayoutHelper> reverse() {
        return this.mReverseLayoutHelpers;
    }

    public static class LayoutHelperItem {
        public LayoutHelper layoutHelper;

        public int getEndPosition() {
            return ((Integer) this.layoutHelper.getRange().getUpper()).intValue();
        }

        public int getStartPosition() {
            return ((Integer) this.layoutHelper.getRange().getLower()).intValue();
        }

        public LayoutHelperItem(LayoutHelper layoutHelper) {
            this.layoutHelper = layoutHelper;
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelperFinder
    public LayoutHelper getLayoutHelper(int i) {
        LayoutHelperItem[] layoutHelperItemArr = this.mSortedLayoutHelpers;
        if (layoutHelperItemArr == null || layoutHelperItemArr.length == 0) {
            return null;
        }
        int length = layoutHelperItemArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) / 2;
            LayoutHelperItem layoutHelperItem = this.mSortedLayoutHelpers[i3];
            if (layoutHelperItem.getStartPosition() > i) {
                length = i3 - 1;
            } else if (layoutHelperItem.getEndPosition() < i) {
                i2 = i3 + 1;
            } else if (layoutHelperItem.getStartPosition() <= i && layoutHelperItem.getEndPosition() >= i) {
                return layoutHelperItem.layoutHelper;
            }
        }
        return null;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelperFinder
    public void setLayouts(List<LayoutHelper> list) {
        this.mLayoutHelpers.clear();
        this.mReverseLayoutHelpers.clear();
        this.mLayoutHelperItems.clear();
        if (list != null) {
            ListIterator<LayoutHelper> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                LayoutHelper next = listIterator.next();
                this.mLayoutHelpers.add(next);
                this.mLayoutHelperItems.add(new LayoutHelperItem(next));
            }
            while (listIterator.hasPrevious()) {
                this.mReverseLayoutHelpers.add(listIterator.previous());
            }
            List<LayoutHelperItem> list2 = this.mLayoutHelperItems;
            LayoutHelperItem[] layoutHelperItemArr = (LayoutHelperItem[]) list2.toArray(new LayoutHelperItem[list2.size()]);
            this.mSortedLayoutHelpers = layoutHelperItemArr;
            Arrays.sort(layoutHelperItemArr, this.mLayoutHelperItemComparator);
        }
    }
}
